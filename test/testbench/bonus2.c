int main() {
  // For-loop construct 3%
  int idx;
  int times;
  times = 10;
  int num1_1;
  int num2_1;
  num1_1 = 1;
  num2_1 = 1;
  for (idx = 0; idx < times; idx = idx + 1) {
    int tmp;
    tmp = num2_1;
    num2_1 = num1_1 + num2_1;
    num1_1 = tmp;
  }
  printf("if %d = 144, For-loop construct pass\n", num2_1);

  // while-loop construct 3%
  int times_1;
  times_1 = 10;
  int num1_2;
  int num2_2;
  num1_2 = 1;
  num2_2 = 1;
  while (times_1 > 0) {
    times_1 = times_1 - 1;
    int tmp_1;
    tmp_1 = num2_2;
    num2_2 = num1_2 + num2_2;
    num1_2 = tmp_1;
  }
  printf("if %d = 144, while-loop construct pass\n", num2_2);

  // Loop construct + if construct 5%
  int LOOP_IF_num;
  LOOP_IF_num = 0;
  int count;
  count = 0;
  while (1 == 1) {
    count = count + 1;
    if (LOOP_IF_num > 10) {
      LOOP_IF_num = LOOP_IF_num + 1;
    } else {
      LOOP_IF_num = LOOP_IF_num + 2;
    }
    if (LOOP_IF_num == 20) {
      break;
    }
  }
  printf("if %d = 14, Loop construct + if construct pass\n", count);
  return 0;
}