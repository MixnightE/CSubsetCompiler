// test assignment operators
#include <stdbool.h>
int main() {
  int x = 0;
  x += 1;
  x -= 1;
  x *= 2;
  x /= 2;
  x %= 2;
  x &= 1;
  x |= 1;
  x ^= 1;
  x <<= 1;
  x >>= 1;
  x = ((2 < 3) ? 1 : 0);
  printf("%d\n", x);  // Should print 1

  bool y = true;
  y = x > 0 && x <= 10 || x == 5;
  printf("%s\n", y ? "true" : "false");  // Should print true
  return 0;
}
