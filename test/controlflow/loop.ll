@.str.1 = private unnamed_addr constant [37 x i8] c"if %d = 45, for-loop construct pass\0A\00"
@.str.0 = private unnamed_addr constant [40 x i8] c"if %d = 144, while-loop construct pass\0A\00"
declare dso_local i32 @printf(i8*, ...)
define dso_local i32 @main() {
entry:
%times1.addr = alloca i32, align 4
store i32 10, i32* %times1.addr, align 4
%num11.addr = alloca i32, align 4
store i32 1, i32* %num11.addr, align 4
%num21.addr = alloca i32, align 4
store i32 1, i32* %num21.addr, align 4
br label %L.0.start
L.0.start:
%t0 = load i32, i32* %times1.addr
%t1 = icmp sgt i32 %t0, 0
br i1 %t1, label %L.0.loop, label %L.0.exit
L.0.loop:
%t3 = load i32, i32* %times1.addr
%t4 = sub i32 %t3, 1
store i32 %t4, i32* %times1.addr, align 4
%tmp1.addr = alloca i32, align 4
%t5 = load i32, i32* %num21.addr, align 4
store i32 %t5, i32* %tmp1.addr, align 4
%t6 = load i32, i32* %num11.addr
%t7 = load i32, i32* %num21.addr
%t8 = add i32 %t6, %t7
store i32 %t8, i32* %num21.addr, align 4
%t9 = load i32, i32* %tmp1.addr
store i32 %t9, i32* %num11.addr, align 4
br label %L.0.start
L.0.exit:
%t10.straddr = getelementptr inbounds [40 x i8], [40 x i8]* @.str.0, i64 0, i64 0
%t11 = load i32, i32* %num21.addr, align 4
%t12 = call i32 (i8*, ...) @printf(i8* %t10.straddr, i32 %t11)
%a1.addr = alloca i32, align 4
store i32 0, i32* %a1.addr, align 4
%b1.addr = alloca i32, align 4
store i32 0, i32* %b1.addr, align 4
%i1.addr = alloca i32, align 4
store i32 0, i32* %i1.addr, align 4
br label %L.1.start
L.1.start:
%t13 = load i32, i32* %i1.addr
%t14 = icmp slt i32 %t13, 10
br i1 %t14, label %L.1.loop, label %L.1.exit
L.1.loop:
%t18 = load i32, i32* %i1.addr
%t19 = srem i32 %t18, 2
%t20 = icmp eq i32 %t19, 0
br i1 %t20, label %L.2.then, label %L.2.else
L.2.then:
%t22 = load i32, i32* %a1.addr
%t23 = load i32, i32* %i1.addr
%t24 = add i32 %t22, %t23
store i32 %t24, i32* %a1.addr, align 4
br label %L.2.end
L.2.else:
%t25 = load i32, i32* %b1.addr
%t26 = load i32, i32* %i1.addr
%t27 = add i32 %t25, %t26
store i32 %t27, i32* %b1.addr, align 4
br label %L.2.end
L.2.end:
%t16 = load i32, i32* %i1.addr, align 4
%t17 = add i32 %t16, 1
store i32 %t17, i32* %i1.addr, align 4
br label %L.1.start
L.1.exit:
%t28.straddr = getelementptr inbounds [37 x i8], [37 x i8]* @.str.1, i64 0, i64 0
%t29 = load i32, i32* %a1.addr
%t30 = load i32, i32* %b1.addr
%t31 = add i32 %t29, %t30
%t32 = call i32 (i8*, ...) @printf(i8* %t28.straddr, i32 %t31)
%LOOP_IF_num1.addr = alloca i32, align 4
store i32 0, i32* %LOOP_IF_num1.addr, align 4
%count1.addr = alloca i32, align 4
store i32 0, i32* %count1.addr, align 4
ret i32 0
}