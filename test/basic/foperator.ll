@.str.7 = private unnamed_addr constant [24 x i8] c"Less than or equal: %s\0A\00"
@.str.10 = private unnamed_addr constant [27 x i8] c"Greater than or equal: %s\0A\00"
@.str.2 = private unnamed_addr constant [18 x i8] c"Subtraction: %lf\0A\00"
@.str.9 = private unnamed_addr constant [6 x i8] c"false\00"
@.str.5 = private unnamed_addr constant [15 x i8] c"Negation: %lf\0A\00"
@.str.15 = private unnamed_addr constant [27 x i8] c"Size of double: %ld bytes\0A\00"
@.str.8 = private unnamed_addr constant [5 x i8] c"true\00"
@.str.6 = private unnamed_addr constant [17 x i8] c"Unary plus: %lf\0A\00"
@.str.4 = private unnamed_addr constant [15 x i8] c"Division: %lf\0A\00"
@.str.13 = private unnamed_addr constant [11 x i8] c"Equal: %s\0A\00"
@.str.3 = private unnamed_addr constant [21 x i8] c"Multiplication: %lf\0A\00"
@.str.12 = private unnamed_addr constant [18 x i8] c"Greater than: %s\0A\00"
@.str.16 = private unnamed_addr constant [42 x i8] c"All valid operators tested successfully.\0A\00"
@.str.14 = private unnamed_addr constant [15 x i8] c"Not equal: %s\0A\00"
@.str.0 = private unnamed_addr constant [27 x i8] c"Size mismatch: %ld vs %ld\0A\00"
@.str.11 = private unnamed_addr constant [15 x i8] c"Less than: %s\0A\00"
@.str.1 = private unnamed_addr constant [15 x i8] c"Addition: %lf\0A\00"
declare dso_local i32 @printf(i8*, ...)
define dso_local i32 @main() {
entry:
%a1.addr = alloca double, align 8
store double 1.000000e+00, double* %a1.addr, align 8
%b1.addr = alloca double, align 8
store double 2.000000e+00, double* %b1.addr, align 8
%c1.addr = alloca double, align 8
%t0 = load double, double* %a1.addr
%t1 = load double, double* %b1.addr
%t2 = fadd double %t0, %t1
store double %t2, double* %c1.addr, align 8
%d1.addr = alloca double, align 8
%t3 = load double, double* %a1.addr
%t4 = load double, double* %b1.addr
%t5 = fsub double %t3, %t4
store double %t5, double* %d1.addr, align 8
%e1.addr = alloca double, align 8
%t6 = load double, double* %a1.addr
%t7 = load double, double* %b1.addr
%t8 = fmul double %t6, %t7
store double %t8, double* %e1.addr, align 8
%f1.addr = alloca double, align 8
%t9 = load double, double* %a1.addr
%t10 = load double, double* %b1.addr
%t11 = fdiv double %t9, %t10
store double %t11, double* %f1.addr, align 8
%g1.addr = alloca double, align 8
%t12 = load double, double* %a1.addr
%t13 = fsub double 0.0, %t12
store double %t13, double* %g1.addr, align 8
%h1.addr = alloca double, align 8
%t14 = load double, double* %b1.addr, align 8
store double %t14, double* %h1.addr, align 8
%s1.addr = alloca i1, align 1
%t15 = load double, double* %a1.addr
%t16 = load double, double* %b1.addr
%t17 = fcmp ule double %t15, %t16
store i1 %t17, i1* %s1.addr, align 1
%t1.addr = alloca i1, align 1
%t18 = load double, double* %a1.addr
%t19 = load double, double* %b1.addr
%t20 = fcmp uge double %t18, %t19
store i1 %t20, i1* %t1.addr, align 1
%u1.addr = alloca i1, align 1
%t21 = load double, double* %a1.addr
%t22 = load double, double* %b1.addr
%t23 = fcmp ult double %t21, %t22
store i1 %t23, i1* %u1.addr, align 1
%v1.addr = alloca i1, align 1
%t24 = load double, double* %a1.addr
%t25 = load double, double* %b1.addr
%t26 = fcmp ugt double %t24, %t25
store i1 %t26, i1* %v1.addr, align 1
%w1.addr = alloca i1, align 1
%t27 = load double, double* %a1.addr
%t28 = load double, double* %b1.addr
%t29 = fcmp ueq double %t27, %t28
store i1 %t29, i1* %w1.addr, align 1
%x1.addr = alloca i1, align 1
%t30 = load double, double* %a1.addr
%t31 = load double, double* %b1.addr
%t32 = fcmp une double %t30, %t31
store i1 %t32, i1* %x1.addr, align 1
%num1.addr = alloca i64, align 8
store i64 8, i64* %num1.addr, align 8
%num21.addr = alloca i64, align 8
store i64 8, i64* %num21.addr, align 8
%t33 = load i64, i64* %num1.addr
%t34 = load i64, i64* %num21.addr
%t35 = icmp ne i64 %t33, %t34
br i1 %t35, label %L.0.then, label %L.0.else
L.0.then:
%t37.straddr = getelementptr inbounds [27 x i8], [27 x i8]* @.str.0, i64 0, i64 0
%t38 = load i64, i64* %num1.addr, align 8
%t39 = load i64, i64* %num21.addr, align 8
%t40 = call i32 (i8*, ...) @printf(i8* %t37.straddr, i64 %t38, i64 %t39)
ret i32 1
br label %L.0.end
L.0.else:
br label %L.0.end
L.0.end:
%t41.straddr = getelementptr inbounds [15 x i8], [15 x i8]* @.str.1, i64 0, i64 0
%t42 = load double, double* %c1.addr, align 8
%t43 = call i32 (i8*, ...) @printf(i8* %t41.straddr, double %t42)
%t44.straddr = getelementptr inbounds [18 x i8], [18 x i8]* @.str.2, i64 0, i64 0
%t45 = load double, double* %d1.addr, align 8
%t46 = call i32 (i8*, ...) @printf(i8* %t44.straddr, double %t45)
%t47.straddr = getelementptr inbounds [21 x i8], [21 x i8]* @.str.3, i64 0, i64 0
%t48 = load double, double* %e1.addr, align 8
%t49 = call i32 (i8*, ...) @printf(i8* %t47.straddr, double %t48)
%t50.straddr = getelementptr inbounds [15 x i8], [15 x i8]* @.str.4, i64 0, i64 0
%t51 = load double, double* %f1.addr, align 8
%t52 = call i32 (i8*, ...) @printf(i8* %t50.straddr, double %t51)
%t53.straddr = getelementptr inbounds [15 x i8], [15 x i8]* @.str.5, i64 0, i64 0
%t54 = load double, double* %g1.addr, align 8
%t55 = call i32 (i8*, ...) @printf(i8* %t53.straddr, double %t54)
%t56.straddr = getelementptr inbounds [17 x i8], [17 x i8]* @.str.6, i64 0, i64 0
%t57 = load double, double* %h1.addr, align 8
%t58 = call i32 (i8*, ...) @printf(i8* %t56.straddr, double %t57)
%t59.straddr = getelementptr inbounds [24 x i8], [24 x i8]* @.str.7, i64 0, i64 0
%t60 = load i1, i1* %s1.addr
br i1 %t60, label %L.1.true, label %L.1.false
L.1.true:
%t61.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.8, i64 0, i64 0
br label %L.1.end
L.1.false:
%t62.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.9, i64 0, i64 0
br label %L.1.end
L.1.end:
%t63.phi = phi i8* [%t61.straddr, %L.1.true], [%t62.straddr, %L.1.false]
%t64 = call i32 (i8*, ...) @printf(i8* %t59.straddr, i8* %t63.phi)
%t65.straddr = getelementptr inbounds [27 x i8], [27 x i8]* @.str.10, i64 0, i64 0
%t66 = load i1, i1* %t1.addr
br i1 %t66, label %L.2.true, label %L.2.false
L.2.true:
%t67.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.8, i64 0, i64 0
br label %L.2.end
L.2.false:
%t68.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.9, i64 0, i64 0
br label %L.2.end
L.2.end:
%t69.phi = phi i8* [%t67.straddr, %L.2.true], [%t68.straddr, %L.2.false]
%t70 = call i32 (i8*, ...) @printf(i8* %t65.straddr, i8* %t69.phi)
%t71.straddr = getelementptr inbounds [15 x i8], [15 x i8]* @.str.11, i64 0, i64 0
%t72 = load i1, i1* %u1.addr
br i1 %t72, label %L.3.true, label %L.3.false
L.3.true:
%t73.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.8, i64 0, i64 0
br label %L.3.end
L.3.false:
%t74.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.9, i64 0, i64 0
br label %L.3.end
L.3.end:
%t75.phi = phi i8* [%t73.straddr, %L.3.true], [%t74.straddr, %L.3.false]
%t76 = call i32 (i8*, ...) @printf(i8* %t71.straddr, i8* %t75.phi)
%t77.straddr = getelementptr inbounds [18 x i8], [18 x i8]* @.str.12, i64 0, i64 0
%t78 = load i1, i1* %v1.addr
br i1 %t78, label %L.4.true, label %L.4.false
L.4.true:
%t79.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.8, i64 0, i64 0
br label %L.4.end
L.4.false:
%t80.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.9, i64 0, i64 0
br label %L.4.end
L.4.end:
%t81.phi = phi i8* [%t79.straddr, %L.4.true], [%t80.straddr, %L.4.false]
%t82 = call i32 (i8*, ...) @printf(i8* %t77.straddr, i8* %t81.phi)
%t83.straddr = getelementptr inbounds [11 x i8], [11 x i8]* @.str.13, i64 0, i64 0
%t84 = load i1, i1* %w1.addr
br i1 %t84, label %L.5.true, label %L.5.false
L.5.true:
%t85.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.8, i64 0, i64 0
br label %L.5.end
L.5.false:
%t86.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.9, i64 0, i64 0
br label %L.5.end
L.5.end:
%t87.phi = phi i8* [%t85.straddr, %L.5.true], [%t86.straddr, %L.5.false]
%t88 = call i32 (i8*, ...) @printf(i8* %t83.straddr, i8* %t87.phi)
%t89.straddr = getelementptr inbounds [15 x i8], [15 x i8]* @.str.14, i64 0, i64 0
%t90 = load i1, i1* %x1.addr
br i1 %t90, label %L.6.true, label %L.6.false
L.6.true:
%t91.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.8, i64 0, i64 0
br label %L.6.end
L.6.false:
%t92.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.9, i64 0, i64 0
br label %L.6.end
L.6.end:
%t93.phi = phi i8* [%t91.straddr, %L.6.true], [%t92.straddr, %L.6.false]
%t94 = call i32 (i8*, ...) @printf(i8* %t89.straddr, i8* %t93.phi)
%t95.straddr = getelementptr inbounds [27 x i8], [27 x i8]* @.str.15, i64 0, i64 0
%t96 = load i64, i64* %num1.addr, align 8
%t97 = call i32 (i8*, ...) @printf(i8* %t95.straddr, i64 %t96)
%t98.straddr = getelementptr inbounds [42 x i8], [42 x i8]* @.str.16, i64 0, i64 0
%t99 = call i32 (i8*, ...) @printf(i8* %t98.straddr)
ret i32 0
}