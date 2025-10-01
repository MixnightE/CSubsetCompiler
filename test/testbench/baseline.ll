@.str.2 = private unnamed_addr constant [10 x i8] c"num2: %d\0A\00"
@.str.1 = private unnamed_addr constant [10 x i8] c"num1: %d\0A\00"
@.str.3 = private unnamed_addr constant [14 x i8] c"baseline end\0A\00"
@.str.0 = private unnamed_addr constant [20 x i8] c"num1: %d, num2: %d\0A\00"
declare dso_local i32 @printf(i8*, ...)
define dso_local i32 @main() {
entry:
%num11.addr = alloca i32, align 4
%num21.addr = alloca i32, align 4
%t0 = sdiv i32 10, 5
%t1 = add i32 2, %t0
%t2 = mul i32 1, 5
%t3 = srem i32 %t2, 7
%t4 = sub i32 %t1, %t3
store i32 %t4, i32* %num11.addr, align 4
%t5 = load i32, i32* %num11.addr
%t6 = load i32, i32* %num11.addr
%t7 = mul i32 %t6, 2
%t8 = add i32 %t5, %t7
%t9 = mul i32 4, 7
%t10 = load i32, i32* %num11.addr
%t11 = mul i32 %t9, %t10
%t12 = sdiv i32 %t11, 14
%t13 = sub i32 %t8, %t12
store i32 %t13, i32* %num21.addr, align 4
%t14.straddr = getelementptr inbounds [20 x i8], [20 x i8]* @.str.0, i64 0, i64 0
%t15 = load i32, i32* %num11.addr, align 4
%t16 = load i32, i32* %num21.addr, align 4
%t17 = call i32 (i8*, ...) @printf(i8* %t14.straddr, i32 %t15, i32 %t16)
%t18 = load i32, i32* %num11.addr
%t19 = load i32, i32* %num21.addr
%t20 = icmp eq i32 %t18, %t19
br i1 %t20, label %L.0.then, label %L.0.else
L.0.then:
store i32 5, i32* %num11.addr, align 4
br label %L.0.end
L.0.else:
store i32 10, i32* %num21.addr, align 4
br label %L.0.end
L.0.end:
%t22.straddr = getelementptr inbounds [20 x i8], [20 x i8]* @.str.0, i64 0, i64 0
%t23 = load i32, i32* %num11.addr, align 4
%t24 = load i32, i32* %num21.addr, align 4
%t25 = call i32 (i8*, ...) @printf(i8* %t22.straddr, i32 %t23, i32 %t24)
%t26 = load i32, i32* %num11.addr
%t27 = load i32, i32* %num21.addr
%t28 = icmp sle i32 %t26, %t27
br i1 %t28, label %L.1.then, label %L.1.else
L.1.then:
%t30 = load i32, i32* %num21.addr
%t31 = load i32, i32* %num11.addr
%t32 = sub i32 %t30, %t31
store i32 %t32, i32* %num11.addr, align 4
br label %L.1.end
L.1.else:
%t33 = load i32, i32* %num11.addr
%t34 = load i32, i32* %num21.addr
%t35 = sub i32 %t33, %t34
store i32 %t35, i32* %num21.addr, align 4
br label %L.1.end
L.1.end:
%t36.straddr = getelementptr inbounds [20 x i8], [20 x i8]* @.str.0, i64 0, i64 0
%t37 = load i32, i32* %num11.addr, align 4
%t38 = load i32, i32* %num21.addr, align 4
%t39 = call i32 (i8*, ...) @printf(i8* %t36.straddr, i32 %t37, i32 %t38)
%t40 = load i32, i32* %num11.addr
%t41 = load i32, i32* %num21.addr
%t42 = add i32 %t41, 1
%t43 = icmp sgt i32 %t40, %t42
br i1 %t43, label %L.2.then, label %L.2.else
L.2.then:
%t45 = load i32, i32* %num21.addr
store i32 %t45, i32* %num11.addr, align 4
br label %L.2.end
L.2.else:
br label %L.2.end
L.2.end:
%t46.straddr = getelementptr inbounds [20 x i8], [20 x i8]* @.str.0, i64 0, i64 0
%t47 = load i32, i32* %num11.addr, align 4
%t48 = load i32, i32* %num21.addr, align 4
%t49 = call i32 (i8*, ...) @printf(i8* %t46.straddr, i32 %t47, i32 %t48)
%t50 = load i32, i32* %num11.addr
%t51 = load i32, i32* %num21.addr
%t52 = icmp ne i32 %t50, %t51
br i1 %t52, label %L.3.then, label %L.3.else
L.3.then:
store i32 0, i32* %num21.addr, align 4
br label %L.3.end
L.3.else:
br label %L.3.end
L.3.end:
%t54.straddr = getelementptr inbounds [10 x i8], [10 x i8]* @.str.1, i64 0, i64 0
%t55 = load i32, i32* %num11.addr, align 4
%t56 = call i32 (i8*, ...) @printf(i8* %t54.straddr, i32 %t55)
%t57.straddr = getelementptr inbounds [10 x i8], [10 x i8]* @.str.2, i64 0, i64 0
%t58 = load i32, i32* %num21.addr, align 4
%t59 = call i32 (i8*, ...) @printf(i8* %t57.straddr, i32 %t58)
%t60.straddr = getelementptr inbounds [14 x i8], [14 x i8]* @.str.3, i64 0, i64 0
%t61 = call i32 (i8*, ...) @printf(i8* %t60.straddr)
ret i32 0
}