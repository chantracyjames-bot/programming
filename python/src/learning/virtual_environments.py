import subprocess
import venv


def main() -> None:
    venv.create('./.temp_venv')
    input()
    subprocess.run(['rm', '-rf', './.temp_venv'], check=True)


if __name__ == '__main__':
    main()
