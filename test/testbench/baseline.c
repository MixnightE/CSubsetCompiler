int main() {
  /* 5% */
  int num1;
  int num2;

  /* 10% */
  num1 = (2 + 10 / 5) - 1 * 5 % 7;             // 1
  num2 = num1 + num1 * 2 - 4 * 7 * num1 / 14;  // 1
  printf("num1: %d, num2: %d\n", num1, num2);  // Debugging output

  /* 10 */
  if (num1 == num2) {
    num1 = 5;
  } else {
    num2 = 10;
  }
  printf("num1: %d, num2: %d\n", num1, num2);  // Debugging output

  /* 10 */
  if (num1 <= num2)
    num1 = num2 - num1;
  else
    num2 = num1 - num2;
  printf("num1: %d, num2: %d\n", num1, num2);  // Debugging output

  /* 5 */
  if (num1 > (num2 + 1)) {
    num1 = num2;
  }
  printf("num1: %d, num2: %d\n", num1, num2);  // Debugging output

  if (num1 != num2)
    num2 = 0;

  /* 5% */
  printf("num1: %d\n", num1);  // 2
  printf("num2: %d\n", num2);  // 2

  /* 5% */
  printf("baseline end\n");
  return 0;
}