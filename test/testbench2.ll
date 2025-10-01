@.str.8 = private unnamed_addr constant [27 x i8] c"Nested if construct pass\0A\00\00"
@.str.11 = private unnamed_addr constant [49 x i8] c"if %d = 14, Loop construct + if construct pass\0A\00\00"
@.str.5 = private unnamed_addr constant [32 x i8] c"Floating point data type pass\0A\00\00"
@.str.10 = private unnamed_addr constant [41 x i8] c"if %d = 144, while-loop construct pass\0A\00\00"
@.str.15 = private unnamed_addr constant [4 x i8] c"F\0A\00\00"
@.str.13 = private unnamed_addr constant [4 x i8] c"B\0A\00\00"
@.str.9 = private unnamed_addr constant [39 x i8] c"if %d = 144, For-loop construct pass\0A\00\00"
@.str.12 = private unnamed_addr constant [4 x i8] c"A\0A\00\00"
@.str.6 = private unnamed_addr constant [32 x i8] c"if %d = 7, Function call pass\0A\00\00"
@.str.3 = private unnamed_addr constant [21 x i8] c"Global variable %d\0A\00\00"
@.str.14 = private unnamed_addr constant [4 x i8] c"C\0A\00\00"
@.str.1 = private unnamed_addr constant [11 x i8] c"num2: %d\0A\00\00"
@.str.7 = private unnamed_addr constant [7 x i8] c"error\00\00"
@.str.0 = private unnamed_addr constant [11 x i8] c"num1: %d\0A\00\00"
@.str.4 = private unnamed_addr constant [25 x i8] c"Logical operation pass\0A\00\00"
@.str.2 = private unnamed_addr constant [15 x i8] c"baseline end\0A\00\00"
declare dso_local i32 @printf(i8*, ...)
@test_num1 = global i32 zeroinitializer, align 4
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
define dso_local void @main() {
entry:
  %num11 = alloca i32, align 4
  %num21 = alloca i32, align 4
  %t3 = sdiv i32 10, 5
  %t4 = add i32 2, %t3
  %t5 = mul i32 1, 5
  %t6 = srem i32 %t5, 7
  %t7 = sub i32 %t4, %t6
  store i32 %t7, i32* %num11.addr, align 4
  %t8 = load i32, i32* %num11.addr
  %t9 = load i32, i32* %num11.addr
  %t10 = mul i32 %t9, 2
  %t11 = add i32 %t8, %t10
  %t12 = mul i32 4, 7
  %t13 = load i32, i32* %num11.addr
  %t14 = mul i32 %t12, %t13
  %t15 = sdiv i32 %t14, 14
  %t16 = sub i32 %t11, %t15
  store i32 %t16, i32* %num21.addr, align 4
  %t17 = load i32, i32* %num11.addr
  %t18 = load i32, i32* %num21.addr
  %t19 = icmp eq i32 %t17, %t18
  br i1 %t19, label %L.0.then, label %L.0.else
L.0.then:
  store i32 5, i32* %num11.addr, align 4
  br label %L.0.end
L.0.else:
  store i32 10, i32* %num21.addr, align 4
  br label %L.0.end
L.0.end:
  %t21 = load i32, i32* %num11.addr
  %t22 = load i32, i32* %num21.addr
  %t23 = icmp sle i32 %t21, %t22
  br i1 %t23, label %L.1.then, label %L.1.else
L.1.then:
  %t25 = load i32, i32* %num21.addr
  %t26 = load i32, i32* %num11.addr
  %t27 = sub i32 %t25, %t26
  store i32 %t27, i32* %num11.addr, align 4
  br label %L.1.end
L.1.else:
  %t28 = load i32, i32* %num11.addr
  %t29 = load i32, i32* %num21.addr
  %t30 = sub i32 %t28, %t29
  store i32 %t30, i32* %num21.addr, align 4
  br label %L.1.end
L.1.end:
  %t31 = load i32, i32* %num11.addr
  %t32 = load i32, i32* %num21.addr
  %t33 = add i32 %t32, 1
  %t34 = icmp sgt i32 %t31, %t33
  br i1 %t34, label %L.2.then, label %L.2.else
L.2.then:
  %t36 = load i32, i32* %num21.addr
  store i32 %t36, i32* %num11.addr, align 4
  br label %L.2.end
L.2.else:
  br label %L.2.end
L.2.end:
  %t37 = load i32, i32* %num11.addr
  %t38 = load i32, i32* %num21.addr
  %t39 = icmp ne i32 %t37, %t38
  br i1 %t39, label %L.3.then, label %L.3.else
L.3.then:
  store i32 0, i32* %num21.addr, align 4
  br label %L.3.end
L.3.else:
  br label %L.3.end
L.3.end:
  %t41.straddr = getelementptr inbounds [11 x i8], [11 x i8]* @.str.0, i64 0, i64 0
  %t42 = load i32, i32* %num11.addr, align 4
  %t43 = call i32 (i8*, ...) @printf(i8* %t41.straddr, i32 %t42)
  %t44.straddr = getelementptr inbounds [11 x i8], [11 x i8]* @.str.1, i64 0, i64 0
  %t45 = load i32, i32* %num21.addr, align 4
  %t46 = call i32 (i8*, ...) @printf(i8* %t44.straddr, i32 %t45)
  %t47.straddr = getelementptr inbounds [15 x i8], [15 x i8]* @.str.2, i64 0, i64 0
  %t48 = call i32 (i8*, ...) @printf(i8* %t47.straddr)
  store i32 1, i32* @test_num1.addr, align 4
  %t49.straddr = getelementptr inbounds [21 x i8], [21 x i8]* @.str.3, i64 0, i64 0
  %t50 = load i32, i32* @test_num1.addr, align 4
  %t51 = call i32 (i8*, ...) @printf(i8* %t49.straddr, i32 %t50)
  %LO_num11 = alloca i32, align 4
  %LO_num21 = alloca i32, align 4
  store i32 10, i32* %LO_num11.addr, align 4
  store i32 5, i32* %LO_num21.addr, align 4
  %t52 = load i32, i32* %LO_num11.addr
  %t53 = load i32, i32* %LO_num21.addr
  %t54 = icmp sge i32 %t52, %t53
  %t55 = load i32, i32* %LO_num11.addr
  %t56 = load i32, i32* %LO_num21.addr
  %t57 = icmp eq i32 %t55, %t56
  %t58 = load i32, i32* %LO_num11.addr
  %t59 = load i32, i32* %LO_num21.addr
  %t60 = icmp sgt i32 %t58, %t59
  %t61 = and i1 %t57, %t60
  %t62 = or i1 %t54, %t61
  br i1 %t62, label %L.4.then, label %L.4.else
L.4.then:
  %t64.straddr = getelementptr inbounds [25 x i8], [25 x i8]* @.str.4, i64 0, i64 0
  %t65 = call i32 (i8*, ...) @printf(i8* %t64.straddr)
  br label %L.4.end
L.4.else:
  br label %L.4.end
L.4.end:
  %Float_num1 = alloca double, align 8
  store double 3.141593e+00, double* %Float_num1.addr, align 8
  %t66 = load double, double* %Float_num1.addr
  %t67 = fcmp ueq double %t66, 3.141593e+00
  br i1 %t67, label %L.5.then, label %L.5.else
L.5.then:
  %t69.straddr = getelementptr inbounds [32 x i8], [32 x i8]* @.str.5, i64 0, i64 0
  %t70 = call i32 (i8*, ...) @printf(i8* %t69.straddr)
  br label %L.5.end
L.5.else:
  br label %L.5.end
L.5.end:
  %t71.straddr = getelementptr inbounds [32 x i8], [32 x i8]* @.str.6, i64 0, i64 0
  %t72 = call i32 (i32, i32) @add(i32 3, i32 4)
  %t73 = call i32 (i8*, ...) @printf(i8* %t71.straddr, i32 %t72)
  %N_if_num11 = alloca i32, align 4
  store i32 10, i32* %N_if_num11.addr, align 4
  %t74 = load i32, i32* %N_if_num11.addr
  %t75 = icmp sgt i32 %t74, 5
  br i1 %t75, label %L.6.then, label %L.6.else
L.6.then:
  %t77 = load i32, i32* %N_if_num11.addr
  %t78 = icmp slt i32 %t77, 2
  br i1 %t78, label %L.7.then, label %L.7.else
L.7.then:
  %t80.straddr = getelementptr inbounds [7 x i8], [7 x i8]* @.str.7, i64 0, i64 0
  %t81 = call i32 (i8*, ...) @printf(i8* %t80.straddr)
  br label %L.7.end
L.7.else:
  %t82.straddr = getelementptr inbounds [27 x i8], [27 x i8]* @.str.8, i64 0, i64 0
  %t83 = call i32 (i8*, ...) @printf(i8* %t82.straddr)
  br label %L.7.end
L.7.end:
  br label %L.6.end
L.6.else:
  br label %L.6.end
L.6.end:
  %idx1 = alloca i32, align 4
  %times1 = alloca i32, align 4
  store i32 10, i32* %times1.addr, align 4
  %num1_11 = alloca i32, align 4
  %num2_11 = alloca i32, align 4
  store i32 1, i32* %num1_11.addr, align 4
  store i32 1, i32* %num2_11.addr, align 4
  store i32 0, i32* %idx1.addr, align 4
  %t84 = load i32, i32* %idx1.addr
  %t85 = load i32, i32* %times1.addr
  %t86 = icmp slt i32 %t84, %t85
  %t87 = load i32, i32* %idx1.addr
  %t88 = add i32 %t87, 1
  store i32 %t88, i32* %idx1.addr, align 4
  %tmp1 = alloca i32, align 4
  %t89 = load i32, i32* %num2_11.addr
  store i32 %t89, i32* %tmp1.addr, align 4
  %t90 = load i32, i32* %num1_11.addr
  %t91 = load i32, i32* %num2_11.addr
  %t92 = add i32 %t90, %t91
  store i32 %t92, i32* %num2_11.addr, align 4
  %t93 = load i32, i32* %tmp1.addr
  store i32 %t93, i32* %num1_11.addr, align 4
  %t94.straddr = getelementptr inbounds [39 x i8], [39 x i8]* @.str.9, i64 0, i64 0
  %t95 = load i32, i32* %num2_11.addr, align 4
  %t96 = call i32 (i8*, ...) @printf(i8* %t94.straddr, i32 %t95)
  %times_11 = alloca i32, align 4
  store i32 10, i32* %times_11.addr, align 4
  %num1_21 = alloca i32, align 4
  %num2_21 = alloca i32, align 4
  store i32 1, i32* %num1_21.addr, align 4
  store i32 1, i32* %num2_21.addr, align 4
  %t97 = load i32, i32* %times_11.addr
  %t98 = icmp sgt i32 %t97, 0
  %t99 = load i32, i32* %times_11.addr
  %t100 = sub i32 %t99, 1
  store i32 %t100, i32* %times_11.addr, align 4
  %tmp_11 = alloca i32, align 4
  %t101 = load i32, i32* %num2_21.addr
  store i32 %t101, i32* %tmp_11.addr, align 4
  %t102 = load i32, i32* %num1_21.addr
  %t103 = load i32, i32* %num2_21.addr
  %t104 = add i32 %t102, %t103
  store i32 %t104, i32* %num2_21.addr, align 4
  %t105 = load i32, i32* %tmp_11.addr
  store i32 %t105, i32* %num1_21.addr, align 4
  %t106.straddr = getelementptr inbounds [41 x i8], [41 x i8]* @.str.10, i64 0, i64 0
  %t107 = load i32, i32* %num2_21.addr, align 4
  %t108 = call i32 (i8*, ...) @printf(i8* %t106.straddr, i32 %t107)
  %LOOP_IF_num1 = alloca i32, align 4
  store i32 0, i32* %LOOP_IF_num1.addr, align 4
  %count1 = alloca i32, align 4
  store i32 0, i32* %count1.addr, align 4
  %t109 = icmp eq i32 1, 1
  %t110 = load i32, i32* %count1.addr
  %t111 = add i32 %t110, 1
  store i32 %t111, i32* %count1.addr, align 4
  %t112 = load i32, i32* %LOOP_IF_num1.addr
  %t113 = icmp sgt i32 %t112, 10
  br i1 %t113, label %L.8.then, label %L.8.else
L.8.then:
  %t115 = load i32, i32* %LOOP_IF_num1.addr
  %t116 = add i32 %t115, 1
  store i32 %t116, i32* %LOOP_IF_num1.addr, align 4
  br label %L.8.end
L.8.else:
  %t117 = load i32, i32* %LOOP_IF_num1.addr
  %t118 = add i32 %t117, 2
  store i32 %t118, i32* %LOOP_IF_num1.addr, align 4
  br label %L.8.end
L.8.end:
  %t119 = load i32, i32* %LOOP_IF_num1.addr
  %t120 = icmp eq i32 %t119, 20
  br i1 %t120, label %L.9.then, label %L.9.else
L.9.then:
  br label %L.9.end
L.9.else:
  br label %L.9.end
L.9.end:
  %t122.straddr = getelementptr inbounds [49 x i8], [49 x i8]* @.str.11, i64 0, i64 0
  %t123 = load i32, i32* %count1.addr, align 4
  %t124 = call i32 (i8*, ...) @printf(i8* %t122.straddr, i32 %t123)
  %score1 = alloca i32, align 4
  store i32 0, i32* %score1.addr, align 4
  %t125 = load i32, i32* %score1.addr
  %t126 = sdiv i32 %t125, 10
  %t127.straddr = getelementptr inbounds [4 x i8], [4 x i8]* @.str.12, i64 0, i64 0
  %t128 = call i32 (i8*, ...) @printf(i8* %t127.straddr)
  %t129.straddr = getelementptr inbounds [4 x i8], [4 x i8]* @.str.13, i64 0, i64 0
  %t130 = call i32 (i8*, ...) @printf(i8* %t129.straddr)
  %t131.straddr = getelementptr inbounds [4 x i8], [4 x i8]* @.str.14, i64 0, i64 0
  %t132 = call i32 (i8*, ...) @printf(i8* %t131.straddr)
  %t133.straddr = getelementptr inbounds [4 x i8], [4 x i8]* @.str.15, i64 0, i64 0
  %t134 = call i32 (i8*, ...) @printf(i8* %t133.straddr)
  ret void
}