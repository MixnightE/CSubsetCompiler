@.str.2 = private unnamed_addr constant [18 x i8] c"Unsigned int: %u\0A\00"
@.str.8 = private unnamed_addr constant [12 x i8] c"String: %s\0A\00"
@.str.4 = private unnamed_addr constant [13 x i8] c"Boolean: %s\0A\00"
@.str.0 = private unnamed_addr constant [13 x i8] c"Integer: %d\0A\00"
@.str.9 = private unnamed_addr constant [38 x i8] c"All valid types tested successfully.\0A\00"
@.str.3 = private unnamed_addr constant [15 x i8] c"Character: %c\0A\00"
@.str.6 = private unnamed_addr constant [6 x i8] c"false\00"
@.str.7 = private unnamed_addr constant [14 x i8] c"Hello, World!\00"
@.str.1 = private unnamed_addr constant [25 x i8] c"Size of num1: %ld bytes\0A\00"
@.str.5 = private unnamed_addr constant [5 x i8] c"true\00"
declare dso_local i32 @printf(i8*, ...)
define dso_local i32 @main() {
entry:
%num11.addr = alloca i32, align 4
store i32 5, i32* %num11.addr, align 4
store i32 10, i32* %num11.addr, align 4
%num21.addr = alloca i64, align 8
store i64 4, i64* %num21.addr, align 8
%uuu1.addr = alloca i32, align 4
store i32 10, i32* %uuu1.addr, align 4
%c1.addr = alloca i8, align 1
store i8 97, i8* %c1.addr, align 1
%b1.addr = alloca i1, align 1
store i1 1, i1* %b1.addr, align 1
%t0.straddr = getelementptr inbounds [13 x i8], [13 x i8]* @.str.0, i64 0, i64 0
%t1 = load i32, i32* %num11.addr, align 4
%t2 = call i32 (i8*, ...) @printf(i8* %t0.straddr, i32 %t1)
%t3.straddr = getelementptr inbounds [25 x i8], [25 x i8]* @.str.1, i64 0, i64 0
%t4 = load i64, i64* %num21.addr, align 8
%t5 = call i32 (i8*, ...) @printf(i8* %t3.straddr, i64 %t4)
%t6.straddr = getelementptr inbounds [18 x i8], [18 x i8]* @.str.2, i64 0, i64 0
%t7 = load i32, i32* %uuu1.addr, align 4
%t8 = call i32 (i8*, ...) @printf(i8* %t6.straddr, i32 %t7)
%t9.straddr = getelementptr inbounds [15 x i8], [15 x i8]* @.str.3, i64 0, i64 0
%t10 = load i8, i8* %c1.addr, align 1
%t11 = call i32 (i8*, ...) @printf(i8* %t9.straddr, i8 %t10)
%t12.straddr = getelementptr inbounds [13 x i8], [13 x i8]* @.str.4, i64 0, i64 0
%t13 = load i1, i1* %b1.addr
br i1 %t13, label %L.0.true, label %L.0.false
L.0.true:
%t14.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.5, i64 0, i64 0
br label %L.0.end
L.0.false:
%t15.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.6, i64 0, i64 0
br label %L.0.end
L.0.end:
%t16.phi = phi i8* [%t14.straddr, %L.0.true], [%t15.straddr, %L.0.false]
%t17 = call i32 (i8*, ...) @printf(i8* %t12.straddr, i8* %t16.phi)
%str1.addr = alloca i8*, align 8
%t18.straddr = getelementptr inbounds [14 x i8], [14 x i8]* @.str.7, i64 0, i64 0
store i8* %t18.straddr, i8** %str1.addr, align 8
%t19.straddr = getelementptr inbounds [12 x i8], [12 x i8]* @.str.8, i64 0, i64 0
%t20 = load i8*, i8** %str1.addr, align 8
%t21 = call i32 (i8*, ...) @printf(i8* %t19.straddr, i8* %t20)
%t22.straddr = getelementptr inbounds [38 x i8], [38 x i8]* @.str.9, i64 0, i64 0
%t23 = call i32 (i8*, ...) @printf(i8* %t22.straddr)
ret i32 0
}