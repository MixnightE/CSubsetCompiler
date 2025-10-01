int add(int a, int b) {
  return a + b;
}

void print_num(int num) {
  printf("num: %d\n", num);
}

void test() {
  return;  // This function is intentionally left empty.
}

int main() {
  print_num(add(3, 4));   // Expected output: num: 7
  print_num(add(10, 5));  // Expected output: num: 15
  print_num(add(0, 0));   // Expected output: num: 0
  print_num(add(-3, 4));  // Expected output: num: 1
  return 0;
}