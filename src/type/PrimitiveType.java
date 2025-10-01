package type;

public class PrimitiveType extends Type {
  public enum Primitive {
    I64,
    U64,
    I32,
    U32,
    I16,
    U16,
    F32,
    F64,
    Bool,
    Char,
    Void,
    Null,
    Label, // for goto, not a real type
    Error;
  }

  private final Primitive prim;

  public PrimitiveType(Primitive prim) {
    this.prim = prim;
  }

  public Primitive getPrimitive() {
    return prim;
  }

  public boolean isSigned() {
    // 判断是否为有符号整数类型
    return prim == Primitive.I64 || prim == Primitive.I32 || prim == Primitive.I16;
  }

  public boolean isUnsigned() {
    // 判断是否为无符号整数类型
    return prim == Primitive.U64 || prim == Primitive.U32 || prim == Primitive.U16;
  }

  public boolean isFloatingPoint() {
    // 判断是否为浮点类型
    return prim == Primitive.F32 || prim == Primitive.F64;
  }
  
  public boolean isInteger() {
    // 判断是否为整数类型（包括有符号和无符号）
    return isSigned() || isUnsigned();
  }

  public boolean isNumber() {
    // 判断是否为数字类型（整数或浮点数）
    return isInteger() || isFloatingPoint();
  }

  public boolean isBool() {
    // 判断是否为布尔类型
    return prim == Primitive.Bool;
  }

  @Override
  public int alignment() {
    // 基本类型的对齐方式通常取决于其大小
    switch (prim) {
      case I64:
      case U64:
      case F64:
        return 8;
      case I32:
      case U32:
      case F32:
        return 4;
      case I16:
      case U16:
        return 2;
      case Bool:
      case Char:
        return 1;
      case Void:
      case Null:
      case Error:
        return 0; // 无实际数据
      default:
        throw new IllegalArgumentException("Unknown primitive type: " + prim);
    }
  }

  public String llvmType() {
    // 返回 LLVM IR 中对应的类型字符串
    switch (prim) {
      case I64:
        return "i64";
      case U64:
        return "i64"; // LLVM 没有无符号整数类型，使用 i64
      case I32:
        return "i32";
      case U32:
        return "i32"; // LLVM 没有无符号整数类型，使用 i32
      case I16:
        return "i16";
      case U16:
        return "i16"; // LLVM 没有无符号整数类型，使用 i16
      case F32:
        return "float";
      case F64:
        return "double";
      case Bool:
        return "i1"; // 布尔值在 LLVM 中通常表示为 i1
      case Char:
        return "i8"; // 字符通常表示为 i8
      case Void:
        return "void";
      case Null:
      case Error:
        return null;
      default:
        throw new IllegalArgumentException("Unknown primitive type: " + prim);
    }
  }

  @Override
  public Type resolve() {
    // 基本类型直接返回自己
    return this;
  }

  @Override
  public String toString() {
    return prim.name().toLowerCase();
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof PrimitiveType)) return false;
    PrimitiveType other = (PrimitiveType) obj;
    return this.prim == other.prim;
  }

  @Override
  public int hashCode() {
    return prim.hashCode();
  }
}
