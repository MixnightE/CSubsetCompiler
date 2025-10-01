@.str.2 = private unnamed_addr constant [48 x i8] c"if %d = 14, Loop construct + if construct pass\0A\00"
@.str.1 = private unnamed_addr constant [40 x i8] c"if %d = 144, while-loop construct pass\0A\00"
@.str.0 = private unnamed_addr constant [38 x i8] c"if %d = 144, For-loop construct pass\0A\00"
declare dso_local i32 @printf(i8*, ...)
define dso_local i32 @main() {
entry:
%idx1.addr = alloca i32, align 4
%times1.addr = alloca i32, align 4
store i32 10, i32* %times1.addr, align 4
%num1_11.addr = alloca i32, align 4
%num2_11.addr = alloca i32, align 4
store i32 1, i32* %num1_11.addr, align 4
store i32 1, i32* %num2_11.addr, align 4
store i32 0, i32* %idx1.addr, align 4
br label %L.0.start
L.0.start:
%t0 = load i32, i32* %idx1.addr
%t1 = load i32, i32* %times1.addr
%t2 = icmp slt i32 %t0, %t1
br i1 %t2, label %L.0.loop, label %L.0.exit
L.0.loop:
%tmp1.addr = alloca i32, align 4
%t6 = load i32, i32* %num2_11.addr
store i32 %t6, i32* %tmp1.addr, align 4
%t7 = load i32, i32* %num1_11.addr
%t8 = load i32, i32* %num2_11.addr
%t9 = add i32 %t7, %t8
store i32 %t9, i32* %num2_11.addr, align 4
%t10 = load i32, i32* %tmp1.addr
store i32 %t10, i32* %num1_11.addr, align 4
%t4 = load i32, i32* %idx1.addr
%t5 = add i32 %t4, 1
store i32 %t5, i32* %idx1.addr, align 4
br label %L.0.start
L.0.exit:
%t11.straddr = getelementptr inbounds [38 x i8], [38 x i8]* @.str.0, i64 0, i64 0
%t12 = load i32, i32* %num2_11.addr, align 4
%t13 = call i32 (i8*, ...) @printf(i8* %t11.straddr, i32 %t12)
%times_11.addr = alloca i32, align 4
store i32 10, i32* %times_11.addr, align 4
%num1_21.addr = alloca i32, align 4
%num2_21.addr = alloca i32, align 4
store i32 1, i32* %num1_21.addr, align 4
store i32 1, i32* %num2_21.addr, align 4
br label %L.1.start
L.1.start:
%t14 = load i32, i32* %times_11.addr
%t15 = icmp sgt i32 %t14, 0
br i1 %t15, label %L.1.loop, label %L.1.exit
L.1.loop:
%t17 = load i32, i32* %times_11.addr
%t18 = sub i32 %t17, 1
store i32 %t18, i32* %times_11.addr, align 4
%tmp_11.addr = alloca i32, align 4
%t19 = load i32, i32* %num2_21.addr
store i32 %t19, i32* %tmp_11.addr, align 4
%t20 = load i32, i32* %num1_21.addr
%t21 = load i32, i32* %num2_21.addr
%t22 = add i32 %t20, %t21
store i32 %t22, i32* %num2_21.addr, align 4
%t23 = load i32, i32* %tmp_11.addr
store i32 %t23, i32* %num1_21.addr, align 4
br label %L.1.start
L.1.exit:
%t24.straddr = getelementptr inbounds [40 x i8], [40 x i8]* @.str.1, i64 0, i64 0
%t25 = load i32, i32* %num2_21.addr, align 4
%t26 = call i32 (i8*, ...) @printf(i8* %t24.straddr, i32 %t25)
%LOOP_IF_num1.addr = alloca i32, align 4
store i32 0, i32* %LOOP_IF_num1.addr, align 4
%count1.addr = alloca i32, align 4
store i32 0, i32* %count1.addr, align 4
br label %L.2.start
L.2.start:
%t27 = icmp eq i32 1, 1
br i1 %t27, label %L.2.loop, label %L.2.exit
L.2.loop:
%t29 = load i32, i32* %count1.addr
%t30 = add i32 %t29, 1
store i32 %t30, i32* %count1.addr, align 4
%t31 = load i32, i32* %LOOP_IF_num1.addr
%t32 = icmp sgt i32 %t31, 10
br i1 %t32, label %L.3.then, label %L.3.else
L.3.then:
%t34 = load i32, i32* %LOOP_IF_num1.addr
%t35 = add i32 %t34, 1
store i32 %t35, i32* %LOOP_IF_num1.addr, align 4
br label %L.3.end
L.3.else:
%t36 = load i32, i32* %LOOP_IF_num1.addr
%t37 = add i32 %t36, 2
store i32 %t37, i32* %LOOP_IF_num1.addr, align 4
br label %L.3.end
L.3.end:
%t38 = load i32, i32* %LOOP_IF_num1.addr
%t39 = icmp eq i32 %t38, 20
br i1 %t39, label %L.4.then, label %L.4.else
L.4.then:
br label %L.2.exit
br label %L.4.end
L.4.else:
br label %L.4.end
L.4.end:
br label %L.2.start
L.2.exit:
%t41.straddr = getelementptr inbounds [48 x i8], [48 x i8]* @.str.2, i64 0, i64 0
%t42 = load i32, i32* %count1.addr, align 4
%t43 = call i32 (i8*, ...) @printf(i8* %t41.straddr, i32 %t42)
ret i32 0
}