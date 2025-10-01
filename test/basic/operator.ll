@.str.2 = private unnamed_addr constant [20 x i8] c"Multiplication: %d\0A\00"
@.str.26 = private unnamed_addr constant [20 x i8] c"Division check: %s\0A\00"
@.str.0 = private unnamed_addr constant [14 x i8] c"Addition: %d\0A\00"
@.str.6 = private unnamed_addr constant [16 x i8] c"Bitwise OR: %d\0A\00"
@.str.20 = private unnamed_addr constant [27 x i8] c"Greater than or equal: %s\0A\00"
@.str.25 = private unnamed_addr constant [26 x i8] c"Multiplication check: %s\0A\00"
@.str.18 = private unnamed_addr constant [16 x i8] c"Inequality: %s\0A\00"
@.str.24 = private unnamed_addr constant [23 x i8] c"Subtraction check: %s\0A\00"
@.str.8 = private unnamed_addr constant [16 x i8] c"Left Shift: %d\0A\00"
@.str.15 = private unnamed_addr constant [16 x i8] c"Logical OR: %s\0A\00"
@.str.12 = private unnamed_addr constant [17 x i8] c"Logical AND: %s\0A\00"
@.str.27 = private unnamed_addr constant [42 x i8] c"All valid operators tested successfully.\0A\00"
@.str.7 = private unnamed_addr constant [17 x i8] c"Bitwise XOR: %d\0A\00"
@.str.1 = private unnamed_addr constant [17 x i8] c"Subtraction: %d\0A\00"
@.str.19 = private unnamed_addr constant [24 x i8] c"Less than or equal: %s\0A\00"
@.str.5 = private unnamed_addr constant [17 x i8] c"Bitwise AND: %d\0A\00"
@.str.17 = private unnamed_addr constant [14 x i8] c"Equality: %s\0A\00"
@.str.23 = private unnamed_addr constant [20 x i8] c"Addition check: %s\0A\00"
@.str.9 = private unnamed_addr constant [17 x i8] c"Right Shift: %d\0A\00"
@.str.14 = private unnamed_addr constant [6 x i8] c"false\00"
@.str.4 = private unnamed_addr constant [13 x i8] c"Modulus: %d\0A\00"
@.str.13 = private unnamed_addr constant [5 x i8] c"true\00"
@.str.11 = private unnamed_addr constant [17 x i8] c"Bitwise NOT: %d\0A\00"
@.str.22 = private unnamed_addr constant [18 x i8] c"Greater than: %s\0A\00"
@.str.10 = private unnamed_addr constant [22 x i8] c"Ternary Operator: %d\0A\00"
@.str.3 = private unnamed_addr constant [14 x i8] c"Division: %d\0A\00"
@.str.21 = private unnamed_addr constant [15 x i8] c"Less than: %s\0A\00"
@.str.16 = private unnamed_addr constant [17 x i8] c"Logical NOT: %s\0A\00"
declare dso_local i32 @printf(i8*, ...)
define dso_local i32 @main() {
entry:
%a1.addr = alloca i32, align 4
store i32 1, i32* %a1.addr, align 4
%b1.addr = alloca i32, align 4
store i32 2, i32* %b1.addr, align 4
%c1.addr = alloca i32, align 4
%t0 = load i32, i32* %a1.addr
%t1 = load i32, i32* %b1.addr
%t2 = add i32 %t0, %t1
store i32 %t2, i32* %c1.addr, align 4
%d1.addr = alloca i32, align 4
%t3 = load i32, i32* %a1.addr
%t4 = load i32, i32* %b1.addr
%t5 = sub i32 %t3, %t4
store i32 %t5, i32* %d1.addr, align 4
%e1.addr = alloca i32, align 4
%t6 = load i32, i32* %a1.addr
%t7 = load i32, i32* %b1.addr
%t8 = mul i32 %t6, %t7
store i32 %t8, i32* %e1.addr, align 4
%f1.addr = alloca i32, align 4
%t9 = load i32, i32* %a1.addr
%t10 = load i32, i32* %b1.addr
%t11 = sdiv i32 %t9, %t10
store i32 %t11, i32* %f1.addr, align 4
%g1.addr = alloca i32, align 4
%t12 = load i32, i32* %a1.addr
%t13 = load i32, i32* %b1.addr
%t14 = srem i32 %t12, %t13
store i32 %t14, i32* %g1.addr, align 4
%h1.addr = alloca i32, align 4
%t15 = load i32, i32* %a1.addr
%t16 = load i32, i32* %b1.addr
%t17 = and i32 %t15, %t16
store i32 %t17, i32* %h1.addr, align 4
%i1.addr = alloca i32, align 4
%t18 = load i32, i32* %a1.addr
%t19 = load i32, i32* %b1.addr
%t20 = or i32 %t18, %t19
store i32 %t20, i32* %i1.addr, align 4
%j1.addr = alloca i32, align 4
%t21 = load i32, i32* %a1.addr
%t22 = load i32, i32* %b1.addr
%t23 = xor i32 %t21, %t22
store i32 %t23, i32* %j1.addr, align 4
%k1.addr = alloca i32, align 4
%t24 = load i32, i32* %a1.addr
%t25 = load i32, i32* %b1.addr
%t26 = shl i32 %t24, %t25
store i32 %t26, i32* %k1.addr, align 4
%l1.addr = alloca i32, align 4
%t27 = load i32, i32* %a1.addr
%t28 = load i32, i32* %b1.addr
%t29 = ashr i32 %t27, %t28
store i32 %t29, i32* %l1.addr, align 4
%m1.addr = alloca i32, align 4
%t30 = load i32, i32* %a1.addr
%t31 = load i32, i32* %b1.addr
%t32 = icmp slt i32 %t30, %t31
br i1 %t32, label %L.0.true, label %L.0.false
L.0.true:
%t33 = load i32, i32* %a1.addr
br label %L.0.end
L.0.false:
%t34 = load i32, i32* %b1.addr
br label %L.0.end
L.0.end:
%t35.phi = phi i32 [%t33, %L.0.true], [%t34, %L.0.false]
store i32 %t35.phi, i32* %m1.addr, align 4
%nnn1.addr = alloca i32, align 4
%t36 = load i32, i32* %a1.addr
%t37 = xor i32 -1, %t36
store i32 %t37, i32* %nnn1.addr, align 4
%n1.addr = alloca i1, align 1
%t38 = load i32, i32* %a1.addr
%t39 = icmp ne i32 %t38, 0
%t40 = load i32, i32* %b1.addr
%t42 = icmp ne i32 %t40, 0
%t41 = and i1 %t39, %t42
store i1 %t41, i1* %n1.addr, align 1
%o1.addr = alloca i1, align 1
%t43 = load i32, i32* %a1.addr
%t44 = icmp ne i32 %t43, 0
%t45 = load i32, i32* %b1.addr
%t47 = icmp ne i32 %t45, 0
%t46 = or i1 %t44, %t47
store i1 %t46, i1* %o1.addr, align 1
%p1.addr = alloca i1, align 1
%t48 = load i32, i32* %a1.addr
%t49 = icmp eq i32 0, %t48
%q1.addr = alloca i1, align 1
%t50 = load i32, i32* %a1.addr
%t51 = load i32, i32* %b1.addr
%t52 = icmp eq i32 %t50, %t51
store i1 %t52, i1* %q1.addr, align 1
%r1.addr = alloca i1, align 1
%t53 = load i32, i32* %a1.addr
%t54 = load i32, i32* %b1.addr
%t55 = icmp ne i32 %t53, %t54
store i1 %t55, i1* %r1.addr, align 1
%s1.addr = alloca i1, align 1
%t56 = load i32, i32* %a1.addr
%t57 = load i32, i32* %b1.addr
%t58 = icmp sle i32 %t56, %t57
store i1 %t58, i1* %s1.addr, align 1
%t1.addr = alloca i1, align 1
%t59 = load i32, i32* %a1.addr
%t60 = load i32, i32* %b1.addr
%t61 = icmp sge i32 %t59, %t60
store i1 %t61, i1* %t1.addr, align 1
%u1.addr = alloca i1, align 1
%t62 = load i32, i32* %a1.addr
%t63 = load i32, i32* %b1.addr
%t64 = icmp slt i32 %t62, %t63
store i1 %t64, i1* %u1.addr, align 1
%v1.addr = alloca i1, align 1
%t65 = load i32, i32* %a1.addr
%t66 = load i32, i32* %b1.addr
%t67 = icmp sgt i32 %t65, %t66
store i1 %t67, i1* %v1.addr, align 1
%w1.addr = alloca i1, align 1
%t68 = load i32, i32* %a1.addr
%t69 = load i32, i32* %b1.addr
%t70 = add i32 %t68, %t69
%t71 = load i32, i32* %c1.addr
%t72 = icmp eq i32 %t70, %t71
store i1 %t72, i1* %w1.addr, align 1
%x1.addr = alloca i1, align 1
%t73 = load i32, i32* %a1.addr
%t74 = load i32, i32* %b1.addr
%t75 = sub i32 %t73, %t74
%t76 = load i32, i32* %d1.addr
%t77 = icmp eq i32 %t75, %t76
store i1 %t77, i1* %x1.addr, align 1
%y1.addr = alloca i1, align 1
%t78 = load i32, i32* %a1.addr
%t79 = load i32, i32* %b1.addr
%t80 = mul i32 %t78, %t79
%t81 = load i32, i32* %e1.addr
%t82 = icmp eq i32 %t80, %t81
store i1 %t82, i1* %y1.addr, align 1
%z1.addr = alloca i1, align 1
%t83 = load i32, i32* %a1.addr
%t84 = load i32, i32* %b1.addr
%t85 = sdiv i32 %t83, %t84
%t86 = load i32, i32* %f1.addr
%t87 = icmp eq i32 %t85, %t86
store i1 %t87, i1* %z1.addr, align 1
%t88.straddr = getelementptr inbounds [14 x i8], [14 x i8]* @.str.0, i64 0, i64 0
%t89 = load i32, i32* %c1.addr, align 4
%t90 = call i32 (i8*, ...) @printf(i8* %t88.straddr, i32 %t89)
%t91.straddr = getelementptr inbounds [17 x i8], [17 x i8]* @.str.1, i64 0, i64 0
%t92 = load i32, i32* %d1.addr, align 4
%t93 = call i32 (i8*, ...) @printf(i8* %t91.straddr, i32 %t92)
%t94.straddr = getelementptr inbounds [20 x i8], [20 x i8]* @.str.2, i64 0, i64 0
%t95 = load i32, i32* %e1.addr, align 4
%t96 = call i32 (i8*, ...) @printf(i8* %t94.straddr, i32 %t95)
%t97.straddr = getelementptr inbounds [14 x i8], [14 x i8]* @.str.3, i64 0, i64 0
%t98 = load i32, i32* %f1.addr, align 4
%t99 = call i32 (i8*, ...) @printf(i8* %t97.straddr, i32 %t98)
%t100.straddr = getelementptr inbounds [13 x i8], [13 x i8]* @.str.4, i64 0, i64 0
%t101 = load i32, i32* %g1.addr, align 4
%t102 = call i32 (i8*, ...) @printf(i8* %t100.straddr, i32 %t101)
%t103.straddr = getelementptr inbounds [17 x i8], [17 x i8]* @.str.5, i64 0, i64 0
%t104 = load i32, i32* %h1.addr, align 4
%t105 = call i32 (i8*, ...) @printf(i8* %t103.straddr, i32 %t104)
%t106.straddr = getelementptr inbounds [16 x i8], [16 x i8]* @.str.6, i64 0, i64 0
%t107 = load i32, i32* %i1.addr, align 4
%t108 = call i32 (i8*, ...) @printf(i8* %t106.straddr, i32 %t107)
%t109.straddr = getelementptr inbounds [17 x i8], [17 x i8]* @.str.7, i64 0, i64 0
%t110 = load i32, i32* %j1.addr, align 4
%t111 = call i32 (i8*, ...) @printf(i8* %t109.straddr, i32 %t110)
%t112.straddr = getelementptr inbounds [16 x i8], [16 x i8]* @.str.8, i64 0, i64 0
%t113 = load i32, i32* %k1.addr, align 4
%t114 = call i32 (i8*, ...) @printf(i8* %t112.straddr, i32 %t113)
%t115.straddr = getelementptr inbounds [17 x i8], [17 x i8]* @.str.9, i64 0, i64 0
%t116 = load i32, i32* %l1.addr, align 4
%t117 = call i32 (i8*, ...) @printf(i8* %t115.straddr, i32 %t116)
%t118.straddr = getelementptr inbounds [22 x i8], [22 x i8]* @.str.10, i64 0, i64 0
%t119 = load i32, i32* %m1.addr, align 4
%t120 = call i32 (i8*, ...) @printf(i8* %t118.straddr, i32 %t119)
%t121.straddr = getelementptr inbounds [17 x i8], [17 x i8]* @.str.11, i64 0, i64 0
%t122 = load i32, i32* %nnn1.addr, align 4
%t123 = call i32 (i8*, ...) @printf(i8* %t121.straddr, i32 %t122)
%t124.straddr = getelementptr inbounds [17 x i8], [17 x i8]* @.str.12, i64 0, i64 0
%t125 = load i1, i1* %n1.addr
br i1 %t125, label %L.1.true, label %L.1.false
L.1.true:
%t126.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.1.end
L.1.false:
%t127.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.1.end
L.1.end:
%t128.phi = phi i8* [%t126.straddr, %L.1.true], [%t127.straddr, %L.1.false]
%t129 = call i32 (i8*, ...) @printf(i8* %t124.straddr, i8* %t128.phi)
%t130.straddr = getelementptr inbounds [16 x i8], [16 x i8]* @.str.15, i64 0, i64 0
%t131 = load i1, i1* %o1.addr
br i1 %t131, label %L.2.true, label %L.2.false
L.2.true:
%t132.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.2.end
L.2.false:
%t133.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.2.end
L.2.end:
%t134.phi = phi i8* [%t132.straddr, %L.2.true], [%t133.straddr, %L.2.false]
%t135 = call i32 (i8*, ...) @printf(i8* %t130.straddr, i8* %t134.phi)
%t136.straddr = getelementptr inbounds [17 x i8], [17 x i8]* @.str.16, i64 0, i64 0
%t137 = load i1, i1* %p1.addr
br i1 %t137, label %L.3.true, label %L.3.false
L.3.true:
%t138.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.3.end
L.3.false:
%t139.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.3.end
L.3.end:
%t140.phi = phi i8* [%t138.straddr, %L.3.true], [%t139.straddr, %L.3.false]
%t141 = call i32 (i8*, ...) @printf(i8* %t136.straddr, i8* %t140.phi)
%t142.straddr = getelementptr inbounds [14 x i8], [14 x i8]* @.str.17, i64 0, i64 0
%t143 = load i1, i1* %q1.addr
br i1 %t143, label %L.4.true, label %L.4.false
L.4.true:
%t144.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.4.end
L.4.false:
%t145.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.4.end
L.4.end:
%t146.phi = phi i8* [%t144.straddr, %L.4.true], [%t145.straddr, %L.4.false]
%t147 = call i32 (i8*, ...) @printf(i8* %t142.straddr, i8* %t146.phi)
%t148.straddr = getelementptr inbounds [16 x i8], [16 x i8]* @.str.18, i64 0, i64 0
%t149 = load i1, i1* %r1.addr
br i1 %t149, label %L.5.true, label %L.5.false
L.5.true:
%t150.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.5.end
L.5.false:
%t151.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.5.end
L.5.end:
%t152.phi = phi i8* [%t150.straddr, %L.5.true], [%t151.straddr, %L.5.false]
%t153 = call i32 (i8*, ...) @printf(i8* %t148.straddr, i8* %t152.phi)
%t154.straddr = getelementptr inbounds [24 x i8], [24 x i8]* @.str.19, i64 0, i64 0
%t155 = load i1, i1* %s1.addr
br i1 %t155, label %L.6.true, label %L.6.false
L.6.true:
%t156.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.6.end
L.6.false:
%t157.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.6.end
L.6.end:
%t158.phi = phi i8* [%t156.straddr, %L.6.true], [%t157.straddr, %L.6.false]
%t159 = call i32 (i8*, ...) @printf(i8* %t154.straddr, i8* %t158.phi)
%t160.straddr = getelementptr inbounds [27 x i8], [27 x i8]* @.str.20, i64 0, i64 0
%t161 = load i1, i1* %t1.addr
br i1 %t161, label %L.7.true, label %L.7.false
L.7.true:
%t162.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.7.end
L.7.false:
%t163.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.7.end
L.7.end:
%t164.phi = phi i8* [%t162.straddr, %L.7.true], [%t163.straddr, %L.7.false]
%t165 = call i32 (i8*, ...) @printf(i8* %t160.straddr, i8* %t164.phi)
%t166.straddr = getelementptr inbounds [15 x i8], [15 x i8]* @.str.21, i64 0, i64 0
%t167 = load i1, i1* %u1.addr
br i1 %t167, label %L.8.true, label %L.8.false
L.8.true:
%t168.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.8.end
L.8.false:
%t169.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.8.end
L.8.end:
%t170.phi = phi i8* [%t168.straddr, %L.8.true], [%t169.straddr, %L.8.false]
%t171 = call i32 (i8*, ...) @printf(i8* %t166.straddr, i8* %t170.phi)
%t172.straddr = getelementptr inbounds [18 x i8], [18 x i8]* @.str.22, i64 0, i64 0
%t173 = load i1, i1* %v1.addr
br i1 %t173, label %L.9.true, label %L.9.false
L.9.true:
%t174.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.9.end
L.9.false:
%t175.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.9.end
L.9.end:
%t176.phi = phi i8* [%t174.straddr, %L.9.true], [%t175.straddr, %L.9.false]
%t177 = call i32 (i8*, ...) @printf(i8* %t172.straddr, i8* %t176.phi)
%t178.straddr = getelementptr inbounds [20 x i8], [20 x i8]* @.str.23, i64 0, i64 0
%t179 = load i1, i1* %w1.addr
br i1 %t179, label %L.10.true, label %L.10.false
L.10.true:
%t180.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.10.end
L.10.false:
%t181.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.10.end
L.10.end:
%t182.phi = phi i8* [%t180.straddr, %L.10.true], [%t181.straddr, %L.10.false]
%t183 = call i32 (i8*, ...) @printf(i8* %t178.straddr, i8* %t182.phi)
%t184.straddr = getelementptr inbounds [23 x i8], [23 x i8]* @.str.24, i64 0, i64 0
%t185 = load i1, i1* %x1.addr
br i1 %t185, label %L.11.true, label %L.11.false
L.11.true:
%t186.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.11.end
L.11.false:
%t187.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.11.end
L.11.end:
%t188.phi = phi i8* [%t186.straddr, %L.11.true], [%t187.straddr, %L.11.false]
%t189 = call i32 (i8*, ...) @printf(i8* %t184.straddr, i8* %t188.phi)
%t190.straddr = getelementptr inbounds [26 x i8], [26 x i8]* @.str.25, i64 0, i64 0
%t191 = load i1, i1* %y1.addr
br i1 %t191, label %L.12.true, label %L.12.false
L.12.true:
%t192.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.12.end
L.12.false:
%t193.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.12.end
L.12.end:
%t194.phi = phi i8* [%t192.straddr, %L.12.true], [%t193.straddr, %L.12.false]
%t195 = call i32 (i8*, ...) @printf(i8* %t190.straddr, i8* %t194.phi)
%t196.straddr = getelementptr inbounds [20 x i8], [20 x i8]* @.str.26, i64 0, i64 0
%t197 = load i1, i1* %z1.addr
br i1 %t197, label %L.13.true, label %L.13.false
L.13.true:
%t198.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.13, i64 0, i64 0
br label %L.13.end
L.13.false:
%t199.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.14, i64 0, i64 0
br label %L.13.end
L.13.end:
%t200.phi = phi i8* [%t198.straddr, %L.13.true], [%t199.straddr, %L.13.false]
%t201 = call i32 (i8*, ...) @printf(i8* %t196.straddr, i8* %t200.phi)
%t202.straddr = getelementptr inbounds [42 x i8], [42 x i8]* @.str.27, i64 0, i64 0
%t203 = call i32 (i8*, ...) @printf(i8* %t202.straddr)
ret i32 0
}