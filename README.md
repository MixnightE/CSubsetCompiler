# CompilerDesign: MyCompiler Introduction
**411410034 羅冠翔**

---

## 語法

### 變數型態 Type

- `int` (i32)
- `short` (i16)
- `long` (i64)
- `uint` (u64)
- `ushort` (u16)
- `ulong` (u64)
#### 浮點數
- `float` (f32)
- `double` (f64)
#### 字元
- `char` (i8)
#### 布林
- `bool` (i1)
#### 其他
- `void` (void)

### Operator
#### Unary
- `sizeof`: for all types without `void`
- `+`: for `integer` and `floating`
- `-`: for `integer` and `floating`
- `!`: for `integer` and `bool`
- `~`: for `integer` and `bool`

#### Binary
- `+`: for `integer` and `floating`
- `-`: for `integer` and `floating`
- `*`: for `integer` and `floating` and `bool`
- `/`: for `integer` and `floating` and `bool`
- `%`: for `integer`
- `&`: for `integer` and `bool`
- `|`: for `integer` and `bool`
- `^`: for `integer` and `bool`
- `<<`: for `integer` and `bool`
- `>>`: for `integer` and `bool`
- `&&`: for `integer` and `bool`
- `||`: for `integer` and `bool`
- `==`: for all types without `void`
- `!=`: for all types without `void`
- `>=`: for all types without `void`
- `<=`: for all types without `void`
- `>`: for all types without `void`
- `<`: for all types without `void`

#### Assignment
- `=`: for all types without `void`
- `+=`: for `integer` and `floating`
- `-=`: for `integer` and `floating`
- `*=`: for all types without `void`
- `/=`: for all types without `void`
- `%=`: for `integer`
- `&=`: for `integer` and `bool`
- `|=`: for `integer` and `bool`
- `^=`: for `integer` and `bool`
- `<<=`: for `integer` and `bool`
- `>>=`: for `integer` and `bool`

### Rules
#### Declaration
- use `<type> <varname>;`
- use `<type> <varname> = <initvalue>`

#### Expression
- allow `(...)`
- allow operators above

#### Statement
- `for`
- `while`
- `if`
- `else`
- `else if`
- `do ... while`
- `continue` in loop
- `break` in loop
- `return` in function

#### Function
- allow function definition
- allow function call
- predefined `printf` function
- `int main() { ...; return 0; }` is needed
- function with return type `void` no need to write `return;` in the end

#### Other
- String literal – supported
- Pointer and array types – supported (no test)
- Primitive ↔ primitive type casting – supported (no test)
- Structures (struct/union/enum) – NOT supported yet
- Switch-case – NOT supported yet
- Const keyword – NOT supported yet
- Variadic — NOT supported yet
- Variable shadowing — supported

## 執行方式

- by makefile
```bash
make # build project
# test a file
make test <test-filename-without-extension>
# test-files-in-testbench, result will in bin/test_results
make test_all
make create_testbench_ll
make clean # remove bin
```