@.str.11 = private unnamed_addr constant [47 x i8] c"a is positive and greater than or equal to 20\0A\00"
@.str.0 = private unnamed_addr constant [24 x i8] c"num1 is less than num2\0A\00"
@.str.1 = private unnamed_addr constant [27 x i8] c"num1 is greater than num2\0A\00"
@.str.8 = private unnamed_addr constant [11 x i8] c"a is zero\0A\00"
@.str.9 = private unnamed_addr constant [32 x i8] c"a is positive and less than 10\0A\00"
@.str.7 = private unnamed_addr constant [19 x i8] c"If construct fail\0A\00"
@.str.3 = private unnamed_addr constant [10 x i8] c"num2: %d\0A\00"
@.str.4 = private unnamed_addr constant [7 x i8] c"%d %d\0A\00"
@.str.12 = private unnamed_addr constant [15 x i8] c"a is negative\0A\00"
@.str.2 = private unnamed_addr constant [10 x i8] c"num1: %d\0A\00"
@.str.5 = private unnamed_addr constant [31 x i8] c"num1 is greater than num2 + 1\0A\00"
@.str.10 = private unnamed_addr constant [37 x i8] c"a is positive and between 10 and 20\0A\00"
@.str.6 = private unnamed_addr constant [19 x i8] c"If construct pass\0A\00"
declare dso_local i32 @printf(i8*, ...)
define dso_local i32 @main() {
entry:
%num11.addr = alloca i32, align 4
store i32 5, i32* %num11.addr, align 4
%num21.addr = alloca i32, align 4
store i32 10, i32* %num21.addr, align 4
%t0 = load i32, i32* %num11.addr
%t1 = load i32, i32* %num21.addr
%t2 = icmp eq i32 %t0, %t1
br i1 %t2, label %L.0.then, label %L.0.else
L.0.then:
store i32 5, i32* %num11.addr, align 4
br label %L.0.end
L.0.else:
store i32 10, i32* %num21.addr, align 4
br label %L.0.end
L.0.end:
%t4 = load i32, i32* %num11.addr
%t5 = load i32, i32* %num21.addr
%t6 = icmp slt i32 %t4, %t5
br i1 %t6, label %L.1.then, label %L.1.else
L.1.then:
%t8.straddr = getelementptr inbounds [24 x i8], [24 x i8]* @.str.0, i64 0, i64 0
%t9 = call i32 (i8*, ...) @printf(i8* %t8.straddr)
%t10 = load i32, i32* %num21.addr
%t11 = load i32, i32* %num11.addr
%t12 = sub i32 %t10, %t11
store i32 %t12, i32* %num11.addr, align 4
br label %L.1.end
L.1.else:
%t13 = load i32, i32* %num11.addr
%t14 = load i32, i32* %num21.addr
%t15 = icmp sgt i32 %t13, %t14
br i1 %t15, label %L.2.then, label %L.2.else
L.2.then:
%t17.straddr = getelementptr inbounds [27 x i8], [27 x i8]* @.str.1, i64 0, i64 0
%t18 = call i32 (i8*, ...) @printf(i8* %t17.straddr)
%t19 = load i32, i32* %num11.addr
%t20 = load i32, i32* %num21.addr
%t21 = sub i32 %t19, %t20
store i32 %t21, i32* %num21.addr, align 4
br label %L.2.end
L.2.else:
store i32 0, i32* %num11.addr, align 4
store i32 0, i32* %num21.addr, align 4
br label %L.2.end
L.2.end:
br label %L.1.end
L.1.end:
%t22.straddr = getelementptr inbounds [10 x i8], [10 x i8]* @.str.2, i64 0, i64 0
%t23 = load i32, i32* %num11.addr, align 4
%t24 = call i32 (i8*, ...) @printf(i8* %t22.straddr, i32 %t23)
%t25.straddr = getelementptr inbounds [10 x i8], [10 x i8]* @.str.3, i64 0, i64 0
%t26 = load i32, i32* %num21.addr, align 4
%t27 = call i32 (i8*, ...) @printf(i8* %t25.straddr, i32 %t26)
%t28.straddr = getelementptr inbounds [7 x i8], [7 x i8]* @.str.4, i64 0, i64 0
%t29 = load i32, i32* %num11.addr
%t30 = load i32, i32* %num21.addr
%t31 = load i32, i32* %num21.addr
%t32 = mul i32 %t30, %t31
%t33 = add i32 %t29, %t32
%t34 = load i32, i32* %num11.addr
%t35 = load i32, i32* %num21.addr
%t36 = add i32 %t34, %t35
%t37 = load i32, i32* %num21.addr
%t38 = mul i32 %t36, %t37
%t39 = call i32 (i8*, ...) @printf(i8* %t28.straddr, i32 %t33, i32 %t38)
%t40 = load i32, i32* %num11.addr
%t41 = load i32, i32* %num21.addr
%t42 = add i32 %t41, 1
%t43 = icmp sgt i32 %t40, %t42
br i1 %t43, label %L.3.then, label %L.3.else
L.3.then:
%t45.straddr = getelementptr inbounds [31 x i8], [31 x i8]* @.str.5, i64 0, i64 0
%t46 = call i32 (i8*, ...) @printf(i8* %t45.straddr)
%t47 = load i32, i32* %num21.addr
store i32 %t47, i32* %num11.addr, align 4
br label %L.3.end
L.3.else:
br label %L.3.end
L.3.end:
%t48 = load i32, i32* %num11.addr
%t49 = load i32, i32* %num21.addr
%t50 = icmp ne i32 %t48, %t49
br i1 %t50, label %L.4.then, label %L.4.else
L.4.then:
store i32 0, i32* %num21.addr, align 4
br label %L.4.end
L.4.else:
br label %L.4.end
L.4.end:
%t52.straddr = getelementptr inbounds [10 x i8], [10 x i8]* @.str.2, i64 0, i64 0
%t53 = load i32, i32* %num11.addr, align 4
%t54 = call i32 (i8*, ...) @printf(i8* %t52.straddr, i32 %t53)
%t55.straddr = getelementptr inbounds [10 x i8], [10 x i8]* @.str.3, i64 0, i64 0
%t56 = load i32, i32* %num21.addr, align 4
%t57 = call i32 (i8*, ...) @printf(i8* %t55.straddr, i32 %t56)
%t58 = load i32, i32* %num11.addr
%t59 = icmp eq i32 %t58, 5
%t60 = load i32, i32* %num21.addr
%t61 = icmp eq i32 %t60, 0
%t62 = and i1 %t59, %t61
br i1 %t62, label %L.5.then, label %L.5.else
L.5.then:
%t64.straddr = getelementptr inbounds [19 x i8], [19 x i8]* @.str.6, i64 0, i64 0
%t65 = call i32 (i8*, ...) @printf(i8* %t64.straddr)
br label %L.5.end
L.5.else:
%t66.straddr = getelementptr inbounds [19 x i8], [19 x i8]* @.str.7, i64 0, i64 0
%t67 = call i32 (i8*, ...) @printf(i8* %t66.straddr)
br label %L.5.end
L.5.end:
%a1.addr = alloca i32, align 4
store i32 6, i32* %a1.addr, align 4
%t68 = load i32, i32* %a1.addr
%t69 = icmp eq i32 %t68, 0
br i1 %t69, label %L.6.then, label %L.6.else
L.6.then:
%t71.straddr = getelementptr inbounds [11 x i8], [11 x i8]* @.str.8, i64 0, i64 0
%t72 = call i32 (i8*, ...) @printf(i8* %t71.straddr)
br label %L.6.end
L.6.else:
%t73 = load i32, i32* %a1.addr
%t74 = icmp sgt i32 %t73, 0
br i1 %t74, label %L.7.then, label %L.7.else
L.7.then:
%t76 = load i32, i32* %a1.addr
%t77 = icmp slt i32 %t76, 10
br i1 %t77, label %L.8.then, label %L.8.else
L.8.then:
%t79.straddr = getelementptr inbounds [32 x i8], [32 x i8]* @.str.9, i64 0, i64 0
%t80 = call i32 (i8*, ...) @printf(i8* %t79.straddr)
br label %L.8.end
L.8.else:
%t81 = load i32, i32* %a1.addr
%t82 = icmp sge i32 %t81, 10
%t83 = load i32, i32* %a1.addr
%t84 = icmp slt i32 %t83, 20
%t85 = and i1 %t82, %t84
br i1 %t85, label %L.9.then, label %L.9.else
L.9.then:
%t87.straddr = getelementptr inbounds [37 x i8], [37 x i8]* @.str.10, i64 0, i64 0
%t88 = call i32 (i8*, ...) @printf(i8* %t87.straddr)
br label %L.9.end
L.9.else:
%t89.straddr = getelementptr inbounds [47 x i8], [47 x i8]* @.str.11, i64 0, i64 0
%t90 = call i32 (i8*, ...) @printf(i8* %t89.straddr)
br label %L.9.end
L.9.end:
br label %L.8.end
L.8.end:
br label %L.7.end
L.7.else:
%t91.straddr = getelementptr inbounds [15 x i8], [15 x i8]* @.str.12, i64 0, i64 0
%t92 = call i32 (i8*, ...) @printf(i8* %t91.straddr)
br label %L.7.end
L.7.end:
br label %L.6.end
L.6.end:
ret i32 0
}