#include <stdio.h>
#include <errno.h>
#include <string.h>

int main() {
    FILE *p_ptr = fopen("general.c", "r");

    if (p_ptr == NULL) {
        perror("Error: ");
        printf("Error: %s", strerror(errno));
    }
}