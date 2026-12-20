import os
import subprocess
from argparse import ArgumentParser, Namespace
from pathlib import Path

EXTENSIONS: dict = {
    'Assembly': ['.asm'],
    'Shell': ['.sh'],
    'C': ['.c', '.h'],
    'C++': ['.cpp', '.cxx', '.hxx', '.hpp'],
    'C#': ['.cs'],
    'CSS': ['.css'],
    'Java': ['.java'],
    'JavaScript': ['.js'],
    'Lua': ['.lua'],
    'SQL': ['.sql', '.db'],
    'HTML': ['.html', '.htm'],
    'Markdown': ['.md'],
    'PowerShell': ['.ps1'],
    'Python': ['.py'],
    'Rust': ['.rs'],
}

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

EXEMPTIONS: list = ['.png', '.jpg', '.webp', '.jpeg', 'gif']

current_repo: str = ''


def main() -> None:
    parser: ArgumentParser = ArgumentParser()
    parser.add_argument(
        '-d',
        '--directory',
        nargs='+',
        type=str,
        required=True,
        dest='dir',
        help='The path to the repository, or repositories.',
    )
    args: Namespace = parser.parse_args()
    for dir in args.dir:
        print(dir)
        path: list[str] = dir.split('/')
        if path[-1] == '':
            path.pop(-1)
        global current_repo
        current_repo = path[-1]
        os.chdir(dir)
        print_header(path[-1])
        langs, total = get_percentage()
        print_table(langs, total)
        print('-' * 57)


def get_percentage() -> tuple[dict, float]:
    term_output = subprocess.run(
        r'github-linguist | awk "{print \$NF, \$1}"',
        shell=True,
        check=True,
        capture_output=True,
        text=True,
    )
    output = term_output.stdout.splitlines()
    languages = dict(lang.split(' ', 1) for lang in output)
    for lang, percent in zip(
        languages.keys(), [i.removesuffix('%') for i in languages.values()]
    ):
        languages[lang] = percent
    return (languages, sum(float(i.removesuffix('%')) for i in languages.values()))


def get_language(file_stuff) -> str:
    ext = Path(file_stuff).suffix.lower()
    if current_repo == 'p_notes':
        if ext in EXEMPTIONS:
            return 'Invalid'
        path_parts = Path(file_stuff).parts
        if len(path_parts) > 1:
            folder_name = path_parts[0].lower()
            for lang, target_folder in P_EXTENSIONS.items():
                if folder_name == target_folder:
                    return lang
        return 'Others'
    for lang, exts in EXTENSIONS.items():
        if ext in EXEMPTIONS:
            return 'Invalid'
        if ext in exts:
            return lang
    return 'Others'


def get_lang_tally():
    files: list[str] = get_term_output()
    total_stats: dict = {'chars': 0, 'lines': 0}
    cur_stats: dict = {
        lang: {'chars': 0, 'lines': 0} for lang in list(EXTENSIONS.keys()) + ['Others']
    }

    for file_stuff in files:
        lang: str = get_language(file_stuff)
        if lang == 'Invalid':
            continue
        with open(file_stuff, 'r', encoding='utf-8') as file:
            content = file.read()
            chars_count = len(content)
            lines_count = content.count('\n') + (1 if content else 0)
            cur_stats[lang]['chars'] += chars_count
            cur_stats[lang]['lines'] += lines_count
            total_stats['chars'] += chars_count
            total_stats['lines'] += lines_count
    return [cur_stats, total_stats]


def get_term_output() -> list[str]:
    term_output = subprocess.run(
        ['git', 'ls-files'], capture_output=True, text=True, check=True
    )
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
    bytes_count: float = 0
    per_lang, total_stuff = get_lang_tally()

    for lang, cur_count in languages.items():
        bytes_count = float(cur_count) / total_count * 100
        if per_lang[lang]['lines'] == 0:
            continue
        print(
            f'| {lang:^10s} : {bytes_count:^6.02f}% : {per_lang[lang]["lines"]:^7,d} : {per_lang[lang]["chars"]:^9,d} : {per_lang[lang]["chars"] / per_lang[lang]["lines"]:^6.02f}pl |'
        )
    print('-' * 57)
    print(
        f'| {"Total":^10s} : {total_count:.02f}% : {total_stuff["lines"]:7,d} : {total_stuff["chars"]:^9,d} : {total_stuff["chars"] / total_stuff["lines"]:^6.02f}pl |'
    )


if __name__ == '__main__':
    main()
