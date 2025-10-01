// Test All Valid Operators of int
#include <stdbool.h>
int main() {
  int a = 1, b = 2;
  int c = a + b;
  int d = a - b;
  int e = a * b;
  int f = a / b;
  int g = a % b;
  int h = a & b;
  int i = a | b;
  int j = a ^ b;
  int k = a << b;
  int l = a >> b;
  int m = (a < b) ? a : b;  // Ternary operator
  int nnn = ~a;             // bitwise NOT
  bool n = a && b;
  bool o = a || b;
  bool p = !a;  // Logical NOT
  bool q = (a == b);
  bool r = (a != b);
  bool s = (a <= b);
  bool t = (a >= b);
  bool u = (a < b);
  bool v = (a > b);
  bool w = (a + b == c);
  bool x = (a - b == d);
  bool y = (a * b == e);
  bool z = (a / b == f);
  // int *a_ptr = &a;
  printf("Addition: %d\n", c);
  printf("Subtraction: %d\n", d);
  printf("Multiplication: %d\n", e);
  printf("Division: %d\n", f);
  printf("Modulus: %d\n", g);
  printf("Bitwise AND: %d\n", h);
  printf("Bitwise OR: %d\n", i);
  printf("Bitwise XOR: %d\n", j);
  printf("Left Shift: %d\n", k);
  printf("Right Shift: %d\n", l);
  printf("Ternary Operator: %d\n", m);
  printf("Bitwise NOT: %d\n", nnn);
  printf("Logical AND: %s\n", n ? "true" : "false");
  printf("Logical OR: %s\n", o ? "true" : "false");
  printf("Logical NOT: %s\n", p ? "true" : "false");
  printf("Equality: %s\n", q ? "true" : "false");
  printf("Inequality: %s\n", r ? "true" : "false");
  printf("Less than or equal: %s\n", s ? "true" : "false");
  printf("Greater than or equal: %s\n", t ? "true" : "false");
  printf("Less than: %s\n", u ? "true" : "false");
  printf("Greater than: %s\n", v ? "true" : "false");
  printf("Addition check: %s\n", w ? "true" : "false");
  printf("Subtraction check: %s\n", x ? "true" : "false");
  printf("Multiplication check: %s\n", y ? "true" : "false");
  printf("Division check: %s\n", z ? "true" : "false");
  printf("All valid operators tested successfully.\n");
  return 0;
}
