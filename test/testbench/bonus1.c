

int test_num;

int add(int a, int b) {
  return a + b;
}

int main() {
  // Global variable 1%
  test_num = 1;
  printf("Global variable %d\n", test_num);

  // Logical operation 3%
  int LO_num1;
  int LO_num2;
  LO_num1 = 10;
  LO_num2 = 5;
  if (LO_num1 >= LO_num2 || ((LO_num1 == LO_num2) && (LO_num1 > LO_num2))) {
    printf("Logical operation pass\n");
  }

  // Floating point data type 3%
  double Float_num;
  Float_num = 3.1415926;
  if (Float_num == 3.1415926) {
    printf("Floating point data type pass\n");
  }

  // Function call 3%
  printf("if %d = 7, Function call pass\n", add(3, 4));

  // 2-level nested if construct 3%
  int N_if_num1;
  N_if_num1 = 10;
  if (N_if_num1 > 5) {
    if (N_if_num1 < 2) {
      printf("error");
    } else {
      printf("Nested if construct pass\n");
    }
  }
  return 0;
}