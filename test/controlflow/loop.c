#include <stdbool.h>

int main() {
  int times = 10;
  int num1 = 1;
  int num2 = 1;

  while (times > 0) {
    times = times - 1;
    int tmp = num2;
    num2 = num1 + num2;
    num1 = tmp;
  }

  printf("if %d = 144, while-loop construct pass\n", num2);

  int a = 0;
  int b = 0;
  for (int i = 0; i < 10; i += 1) {
    if (i % 2 == 0) {
      a = a + i;
    } else {
      b = b + i;
    }
  }

  printf("if %d = 45, for-loop construct pass\n", a + b);

  int LOOP_IF_num = 0;
  int count = 0;

  return 0;
}