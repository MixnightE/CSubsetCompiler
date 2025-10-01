@.str.0 = private unnamed_addr constant [9 x i8] c"num: %d\0A\00"
declare dso_local i32 @printf(i8*, ...)
define dso_local i32 @add(i32 %a1, i32 %b1) {
entry:
%a1.addr = alloca i32, align 4
store i32 %a1, i32* %a1.addr, align 4
%b1.addr = alloca i32, align 4
store i32 %b1, i32* %b1.addr, align 4
%t0 = load i32, i32* %a1.addr
%t1 = load i32, i32* %b1.addr
%t2 = add i32 %t0, %t1
ret i32 %t2
}
define dso_local void @print_num(i32 %num1) {
entry:
%num1.addr = alloca i32, align 4
store i32 %num1, i32* %num1.addr, align 4
%t3.straddr = getelementptr inbounds [9 x i8], [9 x i8]* @.str.0, i64 0, i64 0
%t4 = load i32, i32* %num1.addr, align 4
%t5 = call i32 (i8*, ...) @printf(i8* %t3.straddr, i32 %t4)
ret void
}
define dso_local void @test() {
entry:
ret void
ret void
}
define dso_local i32 @main() {
entry:
%t6 = call i32 (i32, i32) @add(i32 3, i32 4)
call void @print_num(i32 %t6)
%t7 = call i32 (i32, i32) @add(i32 10, i32 5)
call void @print_num(i32 %t7)
%t8 = call i32 (i32, i32) @add(i32 0, i32 0)
call void @print_num(i32 %t8)
%t9 = sub i32 0, 3
%t10 = call i32 (i32, i32) @add(i32 %t9, i32 4)
call void @print_num(i32 %t10)
ret i32 0
}