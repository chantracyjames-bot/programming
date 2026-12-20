import os
import subprocess
from argparse import ArgumentParser, Namespace
from pathlib import Path

from dotenv import load_dotenv
from github import Auth, Github

# will definitely break once a new language is added, *ehem js
# nvm, sql came first
EXTENSIONS: dict = {
    'Assembly': ['.asm'],
    'C': ['.c', '.h'],
    'C++': ['.cpp', '.cxx', '.hxx', '.hpp'],
    'C#': ['.cs'],
    'CSS': ['.css'],
    'HTML': ['.html', '.htm'],
    'Java': ['.java'],
    'JavaScript': ['.js'],
    'Lua': ['.lua'],
    'Markdown': ['.md'],
    'PowerShell': ['.ps1'],
    'Python': ['.py'],
    'Rust': ['.rs'],
    'Shell': ['.sh'],
    'SQL': ['.sql', '.db'],
}

# special edge-case for my p_notes repository mapping folder names to languages
P_EXTENSIONS: dict = {
    'Assembly': 'assembly',
    'Shell': 'bash',
    'C': 'c',
    'C++': 'cpp',
    'C#': 'csharp',
    'CSS': 'css',
    'Java': 'java',
    'JavaScript': 'javascript',
    'HTML': 'html',
    'Markdown': 'markdown',
    'PowerShell': 'powershell',
    'Python': 'python',
    'Rust': 'rust',
    'SQL': 'mysql',
}

# exempts binary-based files to prevent dumb errors
EXEMPTIONS: list = ['.png', '.jpg', '.webp', '.jpeg', 'gif']

# made the .env path global and constant
ENV_PATH = os.environ['HOME'] + '/Documents/Projects/programming/.env'

current_repo: str = ''


# main function
def main() -> None:
    try:
        # enables arguemnts in in the terminal
        parser: ArgumentParser = ArgumentParser()
        # adds a single arguments, accessible via the -d flag
        # requires at least one arguemnt
        parser.add_argument(
            '-d',
            '--directory',
            nargs='+',
            type=str,
            required=True,
            dest='dir',
            help='The path to the repository, or repositories.',
        )
        # converts the argument into a list
        args: Namespace = parser.parse_args()
        # loops through the arguments, becoming an str object
        for dir in args.dir:
            # prints the path, for debugging purposes
            print(dir)
            # splits the path into a list
            path: list[str] = dir.split('/')
            # removes the last element if its empty
            if path[-1] == '':
                path.pop(-1)
            # updates the current_repo gloabl variable
            global current_repo
            current_repo = path[-1]
            # changes the cwd to the root of the git repo
            os.chdir(dir)
            # loads the .env file
            load_dotenv(dotenv_path=ENV_PATH)
            # retrives a GitHub token
            token = os.getenv('TOKEN')
            # creates a Github object
            git: Github = Github(auth=Auth.Token(token))
            # prints the header of the table
            print_header(path[-1])
            langs, total = get_percentage(git, path[-1])
            print_table(langs, total)
            print('-' * 57)
    except Exception as err:
        print('An Exception occured, blame tarcy')
        print(err)
    else:
        # closes the git object
        git.close()


# function to get the percentage and everything
def get_percentage(git: Github, repo: str) -> tuple[dict, float]:
    # retrieves a repostitory using the Github object
    repository = git.get_repo('chantracyjames-bot/' + repo)
    # retrieves the languages present in the repo
    languages: dict = repository.get_languages()
    # removes the 'url' entry, byproduct of the .get_languages() method
    languages.pop('url')
    # adds the 'Others' entry, making sure that unknown files are shown
    languages.update({'Others': 0})
    return (languages, sum(languages.values()))
    # sums up the percentages reported by Github
    # note that the percentages that it returns is in bytes


# checks if the the extension of a file is in the EXTENSIONS dict
def get_language(file_stuff) -> str:
    ext = Path(file_stuff).suffix.lower()
    # if the repository is p_notes
    if current_repo == 'p_notes':
        if ext in EXEMPTIONS:
            return 'Invalid'
        # check parent folder name for special p_notes edge case
        path_parts = Path(file_stuff).parts
        if len(path_parts) > 1:
            folder_name = path_parts[0].lower()
            for lang, target_folder in P_EXTENSIONS.items():
                if folder_name == target_folder:
                    return lang
        return 'Others'
    # for anything other that p_notes
    for lang, exts in EXTENSIONS.items():
        if ext in EXEMPTIONS:
            return 'Invalid'
        if ext in exts:
            return lang
    return 'Others'


# used to get the count of lines and characters
def get_lang_tally():
    # initializes some variables
    files: list[str] = get_term_output()
    total_stats: dict = {'chars': 0, 'lines': 0}
    cur_stats: dict = {
        lang: {'chars': 0, 'lines': 0} for lang in list(EXTENSIONS.keys()) + ['Others']
    }

    # loops through the file provided by the files lists
    for file_stuff in files:
        # checks using the get_language() function if the file is present inside the EXTENSIONS dict
        lang: str = get_language(file_stuff)
        if lang == 'Invalid':
            continue
        with open(file_stuff, 'r', encoding='utf-8') as file:
            content = file.read()
            # per iteration
            chars_count = len(content)
            lines_count = content.count('\n') + (1 if content else 0)
            # per language count
            cur_stats[lang]['chars'] += chars_count
            cur_stats[lang]['lines'] += lines_count
            # total count
            total_stats['chars'] += chars_count
            total_stats['lines'] += lines_count
    # returns the calculated statistics
    return [cur_stats, total_stats]


def get_term_output() -> list[str]:
    # retrieves the terminal output of the 'git ls-files' command
    term_output = subprocess.run(
        ['git', 'ls-files'], capture_output=True, text=True, check=True
    )
    # splits each line stored inside of term_output
    return term_output.stdout.splitlines()


def print_header(repo: str) -> None:
    print('─' * 57)
    print(f'|{repo.upper() + "'s Statistics":^55s}|')
    print('-' * 57)
    print(
        f'| {"Language":^10s} : {"Percent":^7s} : {"Lines":^7s} : {"Chars":^9s} : {"Density":^8s} |'
    )
    print('-' * 57)


def print_table(languages: dict, total_count: float) -> None:
    total_percent: float = 0
    bytes_count: float = 0
    # gets the total lines and characters
    per_lang, total_stuff = get_lang_tally()

    # loops the languages dictionanry
    for lang, cur_count in languages.items():
        # retrieves the true percentage of a language by dividiving by the total
        bytes_count = cur_count / total_count * 100
        # adds the current language's count to the total percentage
        total_percent += bytes_count  # should total to 100.00
        if per_lang[lang]['lines'] == 0:
            continue
        # prints the calculated count
        print(
            f'| {lang:^10s} : {bytes_count:^6.02f}% : {per_lang[lang]["lines"]:^7,d} : {per_lang[lang]["chars"]:^9,d} : {per_lang[lang]["chars"] / per_lang[lang]["lines"]:^6.02f}pl |'
        )
    # prints the bottom portion of the table
    print('-' * 57)
    print(
        f'| {"Total":^10s} : {total_percent:.02f}% : {total_stuff["lines"]:7,d} : {total_stuff["chars"]:^9,d} : {total_stuff["chars"] / total_stuff["lines"]:^6.02f}pl |'
    )


# entry point
if __name__ == '__main__':
    main()
