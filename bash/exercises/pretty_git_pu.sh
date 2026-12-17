#!/usr/bin/env bash
set -euo pipefail

DIRECTORY=""
BRANCH=""
FORCED=false
REMOTES=()
POSITIONAL_ARGS=()

help_output() {
    echo "Usage: $0 [-d DIRECTORY] (-n BRANCH | -f BRANCH) [-b REMOTE ...]"
    exit "${1:-0}"
}

push_single_normal() {
    local remote="$1"
    local output status=0

    output=$(git push --porcelain "$remote" "$BRANCH" 2>&1) || status=$?

    if [[ "$status" -ne 0 ]]; then
        echo "Push to remote branch \"${remote}/${BRANCH}\" failed. Exit code: $status"
        echo "$output"
        exit "$status"
    fi

    if grep -q "^[[:space:]+*]" <<< "$output"; then
        echo "Commits were successfully pushed to ${remote}/${BRANCH}."
    elif grep -q "^=" <<< "$output"; then
        echo "Remote branch \"${remote}/${BRANCH}\" is already up-to-date."
    fi
}

push_single_forced() {
    local remote="$1"
    local output status=0

    output=$(git push --force --porcelain "$remote" "$BRANCH" 2>&1) || status=$?

    if [[ "$status" -ne 0 ]]; then
        echo "Push to remote branch \"${remote}/${BRANCH}\" failed. Exit code: $status"
        echo "$output"
        exit "$status"
    fi

    echo "Commits were successfully pushed to ${remote}/${BRANCH} (forced)."
}

while [[ $# -gt 0 ]]; do
    case "$1" in
        -d)
            [[ -z "${2:-}" || "$2" == -* ]] && { echo "Error: -d requires a directory" >&2; exit 1; }
            DIRECTORY="$2"
            shift 2
        ;;
        -n)
            [[ -z "${2:-}" || "$2" == -* ]] && { echo "Error: -n requires a branch (string)" >&2; exit 1; }
            BRANCH="$2"
            shift 2
        ;;
        -f)
            FORCED=true
            shift
        ;;
        -b)
            shift
            while [[ $# -gt 0 && "$1" != -* ]]; do
                REMOTES+=("$1")
                shift
            done
        ;;
        -h|--help)
            help_output 0
        ;;
        --)
            shift
            POSITIONAL_ARGS+=("$@")
            break
        ;;
        -*)
            echo "Error: Unknown option '$1'" >&2
            help_output 1
        ;;
        *)
            POSITIONAL_ARGS+=("$1")
            shift
        ;;
    esac
done

set -- "${POSITIONAL_ARGS[@]}"

if [[ -z "$BRANCH" ]]; then
    echo "Error: You must provide a branch when using -n." >&2
    help_output 1
fi

if [[ -z "$DIRECTORY" || ! -d "$DIRECTORY" ]]; then
    echo "Error: Directory '$DIRECTORY' does not exist or was not provided." >&2
    exit 1
fi

cd "$DIRECTORY" || exit 1

pids=()
for remote in "${REMOTES[@]}"; do
    if [[ "$FORCED" == true ]]; then
        push_single_forced "$remote" &
    else
        push_single_normal "$remote" &
    fi
    pids+=($!)
done

exit_code=0
for pid in "${pids[@]}"; do
    wait "$pid" || exit_code=$?
done

exit "$exit_code"
