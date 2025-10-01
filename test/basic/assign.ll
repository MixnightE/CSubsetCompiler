@.str.0 = private unnamed_addr constant [4 x i8] c"%d\0A\00"
@.str.1 = private unnamed_addr constant [4 x i8] c"%s\0A\00"
@.str.3 = private unnamed_addr constant [6 x i8] c"false\00"
@.str.2 = private unnamed_addr constant [5 x i8] c"true\00"
declare dso_local i32 @printf(i8*, ...)
define dso_local i32 @main() {
entry:
%x1.addr = alloca i32, align 4
store i32 0, i32* %x1.addr, align 4
%t0 = load i32, i32* %x1.addr, align 4
%t1 = add i32 %t0, 1
store i32 %t1, i32* %x1.addr, align 4
%t2 = load i32, i32* %x1.addr, align 4
%t3 = sub i32 %t2, 1
store i32 %t3, i32* %x1.addr, align 4
%t4 = load i32, i32* %x1.addr, align 4
%t5 = mul i32 %t4, 2
store i32 %t5, i32* %x1.addr, align 4
%t6 = load i32, i32* %x1.addr, align 4
%t7 = sdiv i32 %t6, 2
store i32 %t7, i32* %x1.addr, align 4
%t8 = load i32, i32* %x1.addr, align 4
%t9 = srem i32 %t8, 2
store i32 %t9, i32* %x1.addr, align 4
%t10 = load i32, i32* %x1.addr, align 4
%t11 = and i32 %t10, 1
store i32 %t11, i32* %x1.addr, align 4
%t12 = load i32, i32* %x1.addr, align 4
%t13 = or i32 %t12, 1
store i32 %t13, i32* %x1.addr, align 4
%t14 = load i32, i32* %x1.addr, align 4
%t15 = xor i32 %t14, 1
store i32 %t15, i32* %x1.addr, align 4
%t16 = load i32, i32* %x1.addr, align 4
%t17 = shl i32 %t16, 1
store i32 %t17, i32* %x1.addr, align 4
%t18 = load i32, i32* %x1.addr, align 4
%t19 = ashr i32 %t18, 1
store i32 %t19, i32* %x1.addr, align 4
%t20 = icmp slt i32 2, 3
br i1 %t20, label %L.0.true, label %L.0.false
L.0.true:
br label %L.0.end
L.0.false:
br label %L.0.end
L.0.end:
%t21.phi = phi i32 [1, %L.0.true], [0, %L.0.false]
store i32 %t21.phi, i32* %x1.addr, align 4
%t22.straddr = getelementptr inbounds [4 x i8], [4 x i8]* @.str.0, i64 0, i64 0
%t23 = load i32, i32* %x1.addr, align 4
%t24 = call i32 (i8*, ...) @printf(i8* %t22.straddr, i32 %t23)
%y1.addr = alloca i1, align 1
store i1 1, i1* %y1.addr, align 1
%t25 = load i32, i32* %x1.addr
%t26 = icmp sgt i32 %t25, 0
%t27 = load i32, i32* %x1.addr
%t28 = icmp sle i32 %t27, 10
%t29 = and i1 %t26, %t28
%t30 = load i32, i32* %x1.addr
%t31 = icmp eq i32 %t30, 5
%t32 = or i1 %t29, %t31
store i1 %t32, i1* %y1.addr, align 1
%t33.straddr = getelementptr inbounds [4 x i8], [4 x i8]* @.str.1, i64 0, i64 0
%t34 = load i1, i1* %y1.addr
br i1 %t34, label %L.1.true, label %L.1.false
L.1.true:
%t35.straddr = getelementptr inbounds [5 x i8], [5 x i8]* @.str.2, i64 0, i64 0
br label %L.1.end
L.1.false:
%t36.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.3, i64 0, i64 0
br label %L.1.end
L.1.end:
%t37.phi = phi i8* [%t35.straddr, %L.1.true], [%t36.straddr, %L.1.false]
%t38 = call i32 (i8*, ...) @printf(i8* %t33.straddr, i8* %t37.phi)
ret i32 0
}