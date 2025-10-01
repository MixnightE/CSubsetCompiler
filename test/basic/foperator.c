#include <stdbool.h>
int main() {
  double a = 1.0, b = 2.0;
  double c = a + b;
  double d = a - b;
  double e = a * b;
  double f = a / b;
  double g = -a;
  double h = +b;
  bool s = a <= b;
  bool t = a >= b;
  bool u = a < b;
  bool v = a > b;
  bool w = a == b;
  bool x = a != b;
  long num = sizeof(a);
  long num2 = sizeof(double);
  if (num != num2) {
    printf("Size mismatch: %ld vs %ld\n", num, num2);
    return 1;  // Exit with error if sizes do not match
  }
  printf("Addition: %lf\n", c);
  printf("Subtraction: %lf\n", d);
  printf("Multiplication: %lf\n", e);
  printf("Division: %lf\n", f);
  printf("Negation: %lf\n", g);
  printf("Unary plus: %lf\n", h);
  printf("Less than or equal: %s\n", s ? "true" : "false");
  printf("Greater than or equal: %s\n", t ? "true" : "false");
  printf("Less than: %s\n", u ? "true" : "false");
  printf("Greater than: %s\n", v ? "true" : "false");
  printf("Equal: %s\n", w ? "true" : "false");
  printf("Not equal: %s\n", x ? "true" : "false");
  printf("Size of double: %ld bytes\n", num);
  printf("All valid operators tested successfully.\n");
  return 0;
}