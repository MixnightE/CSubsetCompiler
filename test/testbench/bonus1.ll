@.str.3 = private unnamed_addr constant [31 x i8] c"if %d = 7, Function call pass\0A\00"
@.str.5 = private unnamed_addr constant [26 x i8] c"Nested if construct pass\0A\00"
@.str.0 = private unnamed_addr constant [20 x i8] c"Global variable %d\0A\00"
@.str.4 = private unnamed_addr constant [6 x i8] c"error\00"
@.str.2 = private unnamed_addr constant [31 x i8] c"Floating point data type pass\0A\00"
@.str.1 = private unnamed_addr constant [24 x i8] c"Logical operation pass\0A\00"
declare dso_local i32 @printf(i8*, ...)
@test_num1.addr = global i32 zeroinitializer, align 4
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
define dso_local i32 @main() {
entry:
store i32 1, i32* @test_num1.addr, align 4
%t3.straddr = getelementptr inbounds [20 x i8], [20 x i8]* @.str.0, i64 0, i64 0
%t4 = load i32, i32* @test_num1.addr, align 4
%t5 = call i32 (i8*, ...) @printf(i8* %t3.straddr, i32 %t4)
%LO_num11.addr = alloca i32, align 4
%LO_num21.addr = alloca i32, align 4
store i32 10, i32* %LO_num11.addr, align 4
store i32 5, i32* %LO_num21.addr, align 4
%t6 = load i32, i32* %LO_num11.addr
%t7 = load i32, i32* %LO_num21.addr
%t8 = icmp sge i32 %t6, %t7
%t9 = load i32, i32* %LO_num11.addr
%t10 = load i32, i32* %LO_num21.addr
%t11 = icmp eq i32 %t9, %t10
%t12 = load i32, i32* %LO_num11.addr
%t13 = load i32, i32* %LO_num21.addr
%t14 = icmp sgt i32 %t12, %t13
%t15 = and i1 %t11, %t14
%t16 = or i1 %t8, %t15
br i1 %t16, label %L.0.then, label %L.0.else
L.0.then:
%t18.straddr = getelementptr inbounds [24 x i8], [24 x i8]* @.str.1, i64 0, i64 0
%t19 = call i32 (i8*, ...) @printf(i8* %t18.straddr)
br label %L.0.end
L.0.else:
br label %L.0.end
L.0.end:
%Float_num1.addr = alloca double, align 8
store double 3.141593e+00, double* %Float_num1.addr, align 8
%t20 = load double, double* %Float_num1.addr
%t21 = fcmp ueq double %t20, 3.141593e+00
br i1 %t21, label %L.1.then, label %L.1.else
L.1.then:
%t23.straddr = getelementptr inbounds [31 x i8], [31 x i8]* @.str.2, i64 0, i64 0
%t24 = call i32 (i8*, ...) @printf(i8* %t23.straddr)
br label %L.1.end
L.1.else:
br label %L.1.end
L.1.end:
%t25.straddr = getelementptr inbounds [31 x i8], [31 x i8]* @.str.3, i64 0, i64 0
%t26 = call i32 (i32, i32) @add(i32 3, i32 4)
%t27 = call i32 (i8*, ...) @printf(i8* %t25.straddr, i32 %t26)
%N_if_num11.addr = alloca i32, align 4
store i32 10, i32* %N_if_num11.addr, align 4
%t28 = load i32, i32* %N_if_num11.addr
%t29 = icmp sgt i32 %t28, 5
br i1 %t29, label %L.2.then, label %L.2.else
L.2.then:
%t31 = load i32, i32* %N_if_num11.addr
%t32 = icmp slt i32 %t31, 2
br i1 %t32, label %L.3.then, label %L.3.else
L.3.then:
%t34.straddr = getelementptr inbounds [6 x i8], [6 x i8]* @.str.4, i64 0, i64 0
%t35 = call i32 (i8*, ...) @printf(i8* %t34.straddr)
br label %L.3.end
L.3.else:
%t36.straddr = getelementptr inbounds [26 x i8], [26 x i8]* @.str.5, i64 0, i64 0
%t37 = call i32 (i8*, ...) @printf(i8* %t36.straddr)
br label %L.3.end
L.3.end:
br label %L.2.end
L.2.else:
br label %L.2.end
L.2.end:
ret i32 0
}