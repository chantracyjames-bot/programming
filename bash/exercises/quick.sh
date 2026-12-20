#!/usr/bin/bash

# A shortcut for compiling and running languages with a clean termincal output, using Code Runner.
# Unlike Code Runner's verbose syntax to run programs, this script feeds from Code Runner's arguments without being too verbose.
# Resulting into a cleaner terminal environment, easier to debug and diagnose.

# From:
# cd /home/user/Documents/ && clang++ my_program.cpp -o $HOME/Documents/my_program.o && $HOME/Documents/my_program.o
# To:
# quick -cr cpp_clang /home/user/Documents/ my_program my_program.cpp

# binary folder locations for each language
ASSEMBLY_BIN=("/usr/bin/nasm" "/usr/bin/ld")
BASH_BIN="/usr/bin/bash"
C_BIN="/usr/bin/gcc"
CPP_BIN=("/usr/bin/g++" "/usr/bin/clang++")
CSHARP_BIN="/usr/bin/dotnet"
JAVA_BIN=("/usr/bin/javac" "/usr/bin/java")
JAVASCRIPT_BIN="/usr/bin/node"
LUA_BIN="/usr/bin/lua"
PYTHON_BIN="$PYTHON_VENV/bin/python"
PWSH_BIN="/usr/bin/pwsh"
RUST_BIN="/usr/bin/rustc"

# binary collection
BINARIES=(
	ASSEMBLY_BIN
	BASH_BIN
	C_BIN
	CPP_BIN
	CSHARP_BIN
	JAVA_BIN
	JAVASCRIPT_BIN
	LUA_BIN
	PYTHON_BIN
	PYTHON_BIN
	PWSH_BIN
	RUST_BIN
)

# output folders
ASSEMBLY_OUT="$PROGRAMMING_DIR/assembly/bin"
C_OUT="$PROGRAMMING_DIR/c/bin"
CPP_OUT="$PROGRAMMING_DIR/cpp/bin"
JAVA_OUT="$PROGRAMMING_DIR/java/bin"
RUST_OUT="$PROGRAMMING_DIR/rust/bin"

# functions used for a clean output
separate()      	{ echo "==================================================="; }
print_common()		{ echo "=================== Code Output ==================="; separate; }
print_assembly()	{ echo "============== Code Output: Assembly =============="; separate; }
print_bash()		{ echo "================ Code Output: Bash ================"; separate; }
print_c()			{ echo "================== Code Output: C ================="; separate; }
print_cpp_gpp()		{ echo "============== Code Output: C++ (g++) ============="; separate; }
print_cpp_clang()	{ echo "============= Code Output: C++ (clang) ============"; separate; }
print_csharp()		{ echo "================= Code Output: C# ================="; separate; }
print_java()		{ echo "================ Code Output: Java ================"; separate; }
print_javascript()	{ echo "============= Code Output: JavaScript ============="; separate; }
print_lua()			{ echo "================= Code Output: Lua ================"; separate; }
print_powershell()	{ echo "============= Code Output: PowerShell ============="; separate; }
print_python()		{ echo "=============== Code Output: Python ==============="; separate; }
print_rust()		{ echo "================ Code Output: Rust ================"; separate; }

# help page
help() {
	echo "NAME"
	echo "        quick - A simple Bash script to eliminate verbose Code Runner Terminal Output."
	echo ""
	echo "DESCRIPTION"
	echo "        A shortcut for compiling and running languages with a clean termincal output, using Code Runner."
	echo "        Unlike Code Runner's verbose syntax to run programs, this script feeds from Code Runner's arguments without being too long."
	echo "        # Resulting into a cleaner terminal environment, easier to debug and diagnose."
	echo ""
	echo "SYPNOSIS"
	echo "        quick [OPTIONS] [LANGUAGE] [DIRECTORY] [FILE_WITHOUT_EXTENSION] [FILE_WITH_EXTENTION]"
	echo "        quick [-h | --help]"
	echo ""
	echo "OPTION"
	echo "        -cr, --compile-run"
	echo "                Compiles a given source file to an output directory and runs its output file."
	echo "        -c, --compile"
	echo "                Compiles a given source file and places it in an output directory."
	echo "        -r, --run"
	echo "                Runs a given output file from a specified directory."
	echo "        -s, --separate"
	echo "                Prints the 'Code Output' text header."
	echo "        -wr, --compile-run-with-header"
	echo "                Compiles a given source file and its headers to an output directory and runs its output file. (WIP)"
	echo "        -w, --compile-with-header"
	echo "                Compiles a given source file and its heasders and places it in an output directory. (WIP)"
	echo "NOTE"
	echo "        [DIRECTORY] is the directory where the script will change directory (cd) into."
	echo "        Not where it will place the output files in. Read the source file for more information."
	echo ""
	echo ""
	echo "exit STATUS"
	echo "        0       Success. The script run without any problems."
	echo "        1       Error. An error was encountered during execution."
	echo ""
	echo "EXAMPLES"
	echo "        Compile a C source file from a specific directory."
	echo "                quick -c c $HOME/Documents my_program my_program.c"
	echo "        Run a C++ (clang++) output file from a specified directory."
	echo "                quick -r cpp_clang $HOME/Documents my_program_clang.o"
	echo "        Compile a .rs source file from a specific directory and run it."
	echo "                quick -cr rust $HOME/Documents my_program my_program.rs"
    echo "        Compile a C source file with header files from a specific directory and run it"
    echo "                quick -wr c $HOME/Documents output main.c my_header.c"
}

# validates the executables
check_binaries() {
	local binaryIsValid=true
	for main_bin in "${BINARIES[@]}"; do
		local -n target="$main_bin"

		for bin in "${target[@]}"; do
			if [[ ! -f "$bin" ]] && ! command -v "$bin" >/dev/null 2>&1; then
				echo "Error: Binary '$bin' (from $main_bin) does not exist."
				binaryIsValid=1
			fi
		done
	done
	if [[ ! "${binaryIsValid}" ]]; then
		exit 1
	fi
}

# validates the arguments
check_arguments() {
	case "$1" in
		"-c"|"-cr"|"--compile"|"--compile-run")
			case "$2" in
				"assembly"|"c"|"cpp_gpp"|"cpp_clang"|"java"|"rust")
					if [[ -z "$3" || -z "$4" || -z "$5" ]]; then
						echo "Error: Invalid Input: A directory, a file without extension and a file is required. i.e quick -c lang $HOME/my_folder my_file my_file.ext"
						exit 1
					elif [[ -n "$6" ]]; then
						echo "Error: Too Many Arguments: This option takes only 5 arguments at most."
						exit 1
					fi
				;;
				"bash"|"csharp"|"javascript"|"lua"|"powershell"|"python")
					if [[ -z "$3" || -z "$4" ]]; then
						echo "Error: Invalid Input: A directory, and a file is required. i.e quick -c lang $HOME/my_folder my_file.ext"
						exit 1
					elif [[ -n "$5" ]]; then
						echo "Error: Too Many Arguments: This option takes only 4 arguments at most."
						exit 1
					fi
				;;
				*)
					echo "tarcy sux"
					exit 1
				;;
			esac
		;;
		"-r"|"--run")
			case "$2" in
				"bash"|"c"|"cpp_gpp"|"cpp_clang"|"csharp"|"javascript"|"lua"|"powershell"|"python"|"rust")
					if [[ -z "$3" || -z "$4" ]]; then
						echo "Error: Invalid Input: A directory, and a file is required. i.e quick -r lang $HOME/my_folder my_file.o"
						exit 1
					elif [[ -n "$5" ]]; then
						echo "Error: Too Many Arguments: This option takes only 4 arguments at most."
						exit 1
					fi
				;;
				"assembly"|"java")
					if [[ -z "$3" || -z "$4" ]]; then
						echo "Error: Invalid Input: A directory, and a file without its extension is required. i.e quick -r lang $HOME/my_folder my_file"
						exit 1
					elif [[ -n "$5" ]]; then
						echo "Error: Too Many Arguments: This option takes only 4 arguments at most."
						exit 1
					fi
				;;
				*)
					echo "tarcy sux"
					exit 1
				;;
			esac
        ;;
        "-w"|"--compile-with-header"|"-wr"|"--compile-run-with-header")
			case "$2" in
				"c")
					if [[ -z "$3" || -z "$4" || -z "$5" ]]; then
						echo "Error: Invalid Input: A directory, a file without extension and a file is required. i.e quick -wr lang $HOME/my_folder my_file my_file.ext"
						exit 1
					fi
                    shift; shift; shift; shift; shift;
                    for file in "$@"; do
                        if [[ -z "$file" ]]; then 
                            echo "Error: Invalid Input: A directory, a file without extension, and a main file with its headers is required. i.e. quick -wr lang $HOME/my_folder my_file my_file.ext my_header.ext etc."
                            exit 1
                        fi
                    done
				;;
				*)
					echo "tarcy sux"
					exit 1
				;;
			esac
        ;;
    esac
}

# checks the validity of the file arguments
check_file_validity() {
    if [[ "$1" == "-c" || "$1" == "-cr" || $1 == "--compile" || "$1" == "--compile-run" ]]; then
		case "$2" in
			"assembly")
				if [[ "$3" != *.asm ]]; then
					echo "Error: Invalid Assembly Source File: This script only validates .asm source files."
					exit 1
				fi
			;;
			"bash")
				if [[ "$3" != *.sh ]]; then
					echo "Error: Invalid Bash Script: This script only validates .sh shell script files."
					exit 1
				fi
			;;
			"c")
				if [[ "$3" != *.c && "$3" != *.h ]]; then
					echo "Error: Invalid C Source File: This script only validates .c and, .h source files."
					exit 1
				fi
			;;
			"cpp_clang"|"cpp_gpp")
				case "$3" in
				*.cpp|*.cc|*.cxx|*.h|*.hh|*.hpp)
					:
				;;
				*.c)
					echo "Error: Deprecated Feature: Compiling C using a C++ compiler is deprecated."
					exit 1
				;;
				*)
					echo "Error: Invalid C++ Source File: This script only validates .cpp, .cc, .cxx, .h, .hh, and .hpp source files."
					exit 1
				;;
				esac
			;;
			"csharp")
				if [[ "$3" != *.cs ]]; then
					echo "Error: Invalid C# Source File: This script only validates .cs source files."
					exit 1
				fi
			;;
			"java")
				if [[ "$3" != *.java ]]; then
					echo "Error: Invalid Java Source File: This script only validates .java source files."
					exit 1
				fi
			;;
			"javascript")
				if [[ "$3" != *.js ]]; then
					echo "Error: Invalid JavaScript Source File: This script only validates .js source files."
					exit 1
				fi
			;;
			"lua")
				if [[ "$3" != *.js ]]; then
					echo "Error: Invalid Lua Source File: This script only validates .lua source files."
					exit 1
				fi
			;;
			"powershell")
				if [[ "$3" != *.ps1 ]]; then
					echo "Error: Invalid PowerShell Script: This script only validates .ps1 script files."
					exit 1
				fi
			;;
			"python")
				if [[ "$3" != *.py ]]; then
					echo "Error: Invalid Python Soruce File: This script only validates .py source files."
					exit 1
				fi
			;;
			"rust")
				if [[ "$3" != *.rs ]]; then
					echo "Error: Invalid Rust Source File: This script only validates .rs source files."
					exit 1
				fi
			;;
			*)
				echo "how did you get here?"
			;;
		esac
    elif [[ "$1" == "-w" || "$1" == "--compile-with-header" || "$1" == "-wr" || "$1" == "--compile-run-with-header" ]]; then
        case "$2" in
            "c")
                shift; shift;
                for file in "$@"; do
                    if [[ "$file" != *.c && "$file" != *.h ]]; then
                        echo "Error: Invalid C Source File: This script only validates .c and, .h source files."
                        exit 1
                    fi
                done
            ;;
            *)
                echo "how did you get here?"
            ;;
        esac
	elif [[ "$1" == "-r" || "$1" == "--run" ]]; then
		case "$2" in
			"assembly")
				if [[ "$3" == *.* ]]; then
					echo "Error: Invalid Output File: This script only runs Assembly files without any file extensions."
					exit 1
				fi
			;;
			"bash")
				if [[ "$3" != *.sh ]]; then
					echo "Error: Invalid Output File: This script only runs .sh script files."
					exit 1
				fi
			;;
			"c"|"cpp_clang"|"cpp_gpp"|"rust")
				case "$3" in
					*.o)
						:
					;;
					*)
						echo "Error: Invalid Output File: This script only runs .o output files."
						exit 1
					;;
				esac
			;;
			"csharp")
				if [[ "$3" != *.cs ]]; then
					echo "Error: Invalid Output File: This script only runs .cs source files."
					exit 1
				fi
			;;
			"java")
				if [[ "$3" != *.class ]]; then
					echo "Error: Invalid Output File: When running a Java file, the .java extension is omiited."
					exit 1
				fi
			;;
			"javascript")
				if [[ "$3" != *.js ]]; then
					echo "Error: Invalid Output File: This script only runs .js source files."
					exit 1
				fi
			;;
			"lua")
				if [[ "$3" != *.lua ]]; then
					echo "Error: Invalid Output File: This script only runs .lua source files."
					exit 1
				fi
			;;
			"powershell")
				if [[ "$3" != *.ps1 ]]; then
					echo "Error: Invalid Output File: This script only runs .ps1 script files."
					exit 1
				fi
			;;
			"python")
				if [[ "$3" != *.py ]]; then
					echo "Error: Invalid Output File: This script only runs .py source files."
					exit 1
				fi
			;;
			*)
				echo "how did you get here?"
			;;
		esac
	else
		echo "bug detected, tarcy must be eliminated."
	fi
}

# checks binaries
check_binaries

# checks the validity of the arguments
check_arguments "$@"

# global variables
RUN_TYPE="$1"
shift
RUN_LANGUAGE="$1"
shift

# compiles and runs the output file
if [[ ${RUN_TYPE} == "-cr" || ${RUN_TYPE} == "--compile-run" ]]; then
    DIRECTORY="$1"
    shift
    cd "${DIRECTORY}" || echo "Warning: Chanding directory via command 'cd' failed."
    case "${RUN_LANGUAGE}" in
        "assembly")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			if [[ -f "${ASSEMBLY_OUT}/${OUTPUT_FILE}" ]]; then { 
				rm "${ASSEMBLY_OUT}/${OUTPUT_FILE}" 
			} fi
			"${ASSEMBLY_BIN[0]}" "${INPUT_FILE}" -f elf64 -o "${ASSEMBLY_OUT}/${OUTPUT_FILE}.o"
			"${ASSEMBLY_BIN[1]}" "${ASSEMBLY_OUT}/${OUTPUT_FILE}.o" -o "${ASSEMBLY_OUT}/${OUTPUT_FILE}"
			if [[ -f "${ASSEMBLY_OUT}/${OUTPUT_FILE}" ]]; then { 
				print_assembly
				"${ASSEMBLY_OUT}/${OUTPUT_FILE}" 
			} 
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        "bash")
            # input file
            INPUT_FILE="$1"
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
            shift
			print_bash
            "${BASH_BIN}" "${INPUT_FILE}"
        ;;
        "c")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			if [[ -f "${C_OUT}/${OUTPUT_FILE}.o" ]]; then { 
				rm "${C_OUT}/${OUTPUT_FILE}.o" 
			} 
			fi
			"${C_BIN}" "${INPUT_FILE}" -o "${C_OUT}/${OUTPUT_FILE}.o"
			if [[ -f "${C_OUT}/${OUTPUT_FILE}.o" ]]; then { 
				print_c
				"${C_OUT}/${OUTPUT_FILE}.o" 
			} 
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        "cpp_gpp")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			if [[ -f "${CPP_OUT}/${OUTPUT_FILE}_gpp.o" ]]; then { 
				rm "${CPP_OUT}/${OUTPUT_FILE}_gpp.o" 
			} fi
			"${CPP_BIN[0]}" -std=c++23 -Wall -Wextra -Wpedantic "${INPUT_FILE}" -o "${CPP_OUT}/${OUTPUT_FILE}_gpp.o"
			if [[ -f "${CPP_OUT}/${OUTPUT_FILE}_gpp.o" ]]; then { 
				print_cpp_gpp
				"${CPP_OUT}/${OUTPUT_FILE}_gpp.o" 
			}  
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        "cpp_clang")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			if [[ -f "${CPP_OUT}/${OUTPUT_FILE}_clang.o" ]]; then { 
				rm "${CPP_OUT}/${OUTPUT_FILE}_clang.o" 
			} fi
			"${CPP_BIN[1]}" -std=c++23 -Wall -Wextra -Wpedantic "${INPUT_FILE}" -o "${CPP_OUT}/${OUTPUT_FILE}_clang.o"
			if [[ -f "${CPP_OUT}/${OUTPUT_FILE}_clang.o" ]]; then { 
				print_cpp_clang
				"${CPP_OUT}/${OUTPUT_FILE}_clang.o" 
			}  
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        "csharp")
            # input file
            INPUT_FILE="$1"
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
            shift
            print_csharp
            "${CSHARP_BIN}" run --file "${INPUT_FILE}"
		;;
        "java")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			if [[ -f "${JAVA_OUT}/${OUTPUT_FILE}.class" ]]; then { 
				rm "$JAVA_OUT/${OUTPUT_FILE}.class"
			} fi
			"${JAVA_BIN[0]}" "${INPUT_FILE}" -d "${JAVA_OUT}"
			if [[ -f "${JAVA_OUT}/${OUTPUT_FILE}.class" ]]; then { 
				print_java
				"${JAVA_BIN[1]}" -cp "${JAVA_OUT}" "${OUTPUT_FILE}" 
			}  
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        "javascript")
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			print_javascript
			"${JAVASCRIPT_BIN}" "${INPUT_FILE}"
        ;;
        "lua")
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			print_javascript
			"${LUA_BIN}" "${INPUT_FILE}"
        ;;
        "powershell")
            # input file
            INPUT_FILE="$1"
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
            shift
            print_powershell
            "${PWSH_BIN}" -NoProfile "${INPUT_FILE}"
		;;		
        "python")
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			print_python
			"${PYTHON_BIN}" -u "${INPUT_FILE}"
        ;;
        "rust")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			if [[ -f "${RUST_OUT}/${OUTPUT_FILE}.o" ]]; then { 
				rm "${RUST_OUT}/${OUTPUT_FILE}.o" 
			} fi
			"${RUST_BIN}" "${INPUT_FILE}" -o "${RUST_OUT}/${OUTPUT_FILE}.o"
			if [[ -f "${RUST_OUT}/${OUTPUT_FILE}.o" ]]; then { 
				print_rust
				"${RUST_OUT}/${OUTPUT_FILE}.o" 
			}  
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        *)
            echo "how did you get here?"
        ;;
    esac
# only compiles the file
elif [[ ${RUN_TYPE} == "-c" || ${RUN_TYPE} == "--compile" ]]; then
    DIRECTORY="$1"
    shift
    cd "${DIRECTORY}" || echo "Warning: Chanding directory via command 'cd' failed."
    case "${RUN_LANGUAGE}" in
		"assembly")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			"${ASSEMBLY_BIN[0]}" "${INPUT_FILE}" -f elf64 -o "${ASSEMBLY_OUT}/${OUTPUT_FILE}.o"
			"${ASSEMBLY_BIN[1]}" "${ASSEMBLY_OUT}/${OUTPUT_FILE}.o" -o "${ASSEMBLY_OUT}/${OUTPUT_FILE}"
			echo "Finished: Assembly Program Compiled: Build output is at '${ASSEMBLY_OUT}/${OUTPUT_FILE}'."
		;;
		"bash")
			echo "Finished: Note: Bash scripts are automatically compiled when run."
		;;
        "c")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
			check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			"${C_BIN}" "${INPUT_FILE}" -o "${C_OUT}/${OUTPUT_FILE}.o"
			echo "Finished: C Program Compiled: Build output is at '${C_OUT}/${OUTPUT_FILE}.o.'"
		;;
		"cpp_gpp")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
			check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			"${CPP_BIN[0]}" -std=c++23 -Wall -Wextra -Wpedantic "${INPUT_FILE}" -o "${CPP_OUT}/${OUTPUT_FILE}_gpp.o"
			echo "Finished: C++ Program Compiled: Build output is at '${CPP_OUT}/${OUTPUT_FILE}_gpp.o'."
		;;
		"cpp_clang")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
			check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			"${CPP_BIN[1]}" -std=c++23 -Wall -Wextra -Wpedantic "${INPUT_FILE}" -o "${CPP_OUT}/${OUTPUT_FILE}_clang.o"
			echo "Finished: C++ Program Compiled: Build output is at '${CPP_OUT}/${OUTPUT_FILE}_clang.o'."
		;;
		"csharp")
			echo "Finished: Note: Python programs are automatically compiled when run."
		;;
		"java")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
			check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			"${JAVA_BIN[0]}" "${INPUT_FILE}" -d "${JAVA_OUT}"
			echo "Finished: Java Program Compiled: Build output is at '${JAVA_OUT}/${OUTPUT_FILE}.class'."
		;;
		"javascript")
			echo "Finished: Note: JavaScript programs are automatically compiled when run."
		;;
		"lua")
			echo "Finished: Note: Lua programs are automatically compiled when run."
		;;
		"powershell")
			echo "Finished: Note: PowerShell programs are automatically compiled when run."
		;;
		"python")
			echo "Finished: Note: Python programs are automatically compiled when run."
		;;
		"rust")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
			check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			"${RUST_BIN}" "${INPUT_FILE}" -o "${RUST_OUT}/${OUTPUT_FILE}.o"
			echo "Finished: Rust Program Compiled: Build output is at '${RUST_OUT}/${OUTPUT_FILE}.o'."
		;; 
        *)
            echo "how did you get here?"
        ;;
    esac
# compiles the file with its headers and runs the output file
elif [[ ${RUN_TYPE} == "-wr" || ${RUN_TYPE} == "--compile-run-with-header" ]]; then
    DIRECTORY="$1"
    shift
    cd "${DIRECTORY}" || echo "Warning: Chanding directory via command 'cd' failed."
    case "${RUN_LANGUAGE}" in
        "c")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}" "$@"
			if [[ -f "${C_OUT}/${OUTPUT_FILE}.o" ]]; then { 
				rm "${C_OUT}/${OUTPUT_FILE}.o" 
			} 
			fi
			"${C_BIN}" "${INPUT_FILE}" "${@}" -o "${C_OUT}/${OUTPUT_FILE}.o"
			if [[ -f "${C_OUT}/${OUTPUT_FILE}.o" ]]; then { 
				print_c
				"${C_OUT}/${OUTPUT_FILE}.o" 
			} 
			else 
				echo "Error: File Not Found: Did the source file/s successfully compiled?"
			fi
        ;;
        *)
            echo "how did you get here?"
        ;;
    esac
# only compiles the file with its headers
elif [[ ${RUN_TYPE} == "-w" || ${RUN_TYPE} == "--compile-with-header" ]]; then
    DIRECTORY="$1"
    shift
    cd "${DIRECTORY}" || echo "Warning: Chanding directory via command 'cd' failed."
    case "${RUN_LANGUAGE}" in
        "c")
            # no extensions
            OUTPUT_FILE="${1%.*}"
            shift
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}" "$@"
			if [[ -f "${C_OUT}/${OUTPUT_FILE}.o" ]]; then { 
				rm "${C_OUT}/${OUTPUT_FILE}.o" 
			} 
			fi
			"${C_BIN}" "${INPUT_FILE}" "${@}" -o "${C_OUT}/${OUTPUT_FILE}.o"
			echo "Finished: C Program Compiled: Build output is at '${C_OUT}/${OUTPUT_FILE}.o.'"
        ;;
        *)
            echo "how did you get here?"
        ;;
    esac
# only runs the output file
elif [[ ${RUN_TYPE} == "-r" || ${RUN_TYPE} == "--run" ]]; then
    DIRECTORY="$1"
    shift
    cd "${DIRECTORY}" || echo "Warning: Chanding directory via command 'cd' failed."
    case "${RUN_LANGUAGE}" in
        "assembly")
            # no extensions
            COMPILED_FILE="${1}"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${COMPILED_FILE}"
			if [[ -f "${ASSEMBLY_OUT}/${COMPILED_FILE}" ]]; then { 
				print_assembly
				"${ASSEMBLY_OUT}/${COMPILED_FILE}" 
			} 
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        "bash")
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			print_bash
            bash "${INPUT_FILE}"
        ;;
        "c")
            # no extensions
            COMPILED_FILE="${1}"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${COMPILED_FILE}"
			if [[ -f "${C_OUT}/${COMPILED_FILE}" ]]; then { 
				print_c
				"${C_OUT}/${COMPILED_FILE}" 
			} 
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        "cpp_gpp")
            # no extensions
            COMPILED_FILE="${1}"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${COMPILED_FILE}"
			if [[ -f "${CPP_OUT}/${COMPILED_FILE}" ]]; then { 
				print_cpp_gpp
				"${CPP_OUT}/${COMPILED_FILE}" 
			}  
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        "cpp_clang")
            # no extensions
            COMPILED_FILE="${1}"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${COMPILED_FILE}"
			if [[ -f "${CPP_OUT}/${COMPILED_FILE}" ]]; then { 
				print_cpp_clang
				"${CPP_OUT}/${COMPILED_FILE}" 
			}  
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        "csharp")
            # input file
            INPUT_FILE="$1"
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
            shift
            print_csharp
            "${CSHARP_BIN}" run --file "${INPUT_FILE}" --no-restore --no-dependencies
		;;
        "java")
            # no extensions
            COMPILED_FILE="${1}"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${COMPILED_FILE}"
			if [[ -f "${JAVA_OUT}/${COMPILED_FILE}" ]]; then { 
				print_java
				"${JAVA_BIN[1]}" -cp "${JAVA_OUT}" "${COMPILED_FILE%.*}" 
			}  
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        "javascript")
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			print_javascript
			"${JAVASCRIPT_BIN}" "${INPUT_FILE}"
        ;;
        "lua")
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			print_javascript
			"${LUA_BIN}" "${INPUT_FILE}"
        ;;
        "powershell")
            # input file
            INPUT_FILE="$1"
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
            shift
            print_powershell
            "${PWSH_BIN}" -NoProfile "${INPUT_FILE}"
		;;
        "python")
            # input file
            INPUT_FILE="$1"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${INPUT_FILE}"
			print_python
			"${PYTHON_BIN}" -u "${INPUT_FILE}"
        ;;
        "rust")
            # no extensions
            COMPILED_FILE="${1}"
            shift
            check_file_validity "${RUN_TYPE}" "${RUN_LANGUAGE}" "${COMPILED_FILE}"
			if [[ -f "${RUST_OUT}/${COMPILED_FILE}" ]]; then { 
				print_rust
				"${RUST_OUT}/${COMPILED_FILE}" 
			}  
			else 
				echo "Error: File Not Found: Did the source file successfully compiled?"
			fi
        ;;
        *)
            echo "how did you get here?"
        ;;
    esac
# prints the separators
elif [[ ${RUN_TYPE} == "-s" || ${RUN_TYPE} == "--separate" ]]; then
    case "${RUN_LANGUAGE}" in
		"simple")
			separate
		;;
		"common")
			print_common
		;;
		"assembly")
			print_assembly
		;;
		"bash")
			print_bash
		;;
		"c")
			print_c
		;;
		"cpp_gpp")
			print_cpp_gpp
		;;
		"cpp_clang")
			print_cpp_clang
		;;
		"csharp")
			print_csharp
		;;
		"java")
			print_java
		;;
		"javascript")
			print_javascript
		;;
		"lua")
			print_lua
		;;
		"powershell")
			print_powershell
		;;
		"python")
			print_python
		;;
		"rust")
			print_rust
		;;
		*)
			echo "tell tarcy to git gud"
		;;
    esac
# prints the help page
elif [[ "${RUN_TYPE}" == "-h" || "${RUN_TYPE}" == "--help" ]]; then
    help
# runs when the input option is invalid
else
    echo "Error: Invalid Argument: '${RUN_TYPE}' is not a valid argument."
	echo "SYPNOSIS"
	echo "        quick [OPTIONS] [LANGUAGE] [DIRECTORY] [FILE_WITHOUT_EXTENSION] [FILE_WITH_EXTENSION]"
	echo "        quick [-h | --help]"
fi
# might get roasted for the amount of conditional statements