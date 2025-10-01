#include <stdbool.h>
#define uint unsigned int
#define ulong unsigned long
int main() {
  int num1 = 5;
  num1 = 10;
  long num2 = sizeof(num1);
  uint uuu = 10u;
  char c = 'a';
  bool b = true;
  printf("Integer: %d\n", num1);
  printf("Size of num1: %ld bytes\n", num2);
  printf("Unsigned int: %u\n", uuu);
  printf("Character: %c\n", c);
  printf("Boolean: %s\n", b ? "true" : "false");
  char* str = "Hello, World!";
  printf("String: %s\n", str);
  printf("All valid types tested successfully.\n");
  return 0;
}