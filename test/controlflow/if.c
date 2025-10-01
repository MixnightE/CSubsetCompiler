int main() {
  // If construct 10%
  int num1 = 5;
  int num2 = 10;

  if (num1 == num2) {
    num1 = 5;
  } else {
    num2 = 10;
  }

  if (num1 < num2) {
    printf("num1 is less than num2\n");
    num1 = num2 - num1;
  } else if (num1 > num2) {
    printf("num1 is greater than num2\n");
    num2 = num1 - num2;
  } else {
    num1 = 0;
    num2 = 0;
  }
  printf("num1: %d\n", num1);  // Expected output: 2
  printf("num2: %d\n", num2);  // Expected output: 2

  printf("%d %d\n", num1 + num2 * num2, (num1 + num2) * num2);  // Expected output: 105 150

  if (num1 > (num2 + 1)) {
    printf("num1 is greater than num2 + 1\n");
    num1 = num2;
  }

  if (num1 != num2) {
    num2 = 0;
  }

  printf("num1: %d\n", num1);  // Expected output: 5
  printf("num2: %d\n", num2);  // Expected output: 0

  if (num1 == 5 && num2 == 0) {
    printf("If construct pass\n");
  } else {
    printf("If construct fail\n");
  }

  int a = 6;
  if (a == 0) {
    printf("a is zero\n");
  } else {
    if (a > 0) {
      if (a < 10) {
        printf("a is positive and less than 10\n");
      } else if (a >= 10 && a < 20) {
        printf("a is positive and between 10 and 20\n");
      } else {
        printf("a is positive and greater than or equal to 20\n");
      }
    } else {
      printf("a is negative\n");
    }
  }

  return 0;
}