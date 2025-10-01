package type;

public class ArrayType extends Type {
  private final Type type;
  private final int size;

  public ArrayType(Type t, int size) {
    this.type = t;
    this.size = size;
  }

  public int getSize() {
    return size;
  }

  public Type getInnerType() {
    return type;
  }

  @Override
  public String llvmType() {
    // LLVM 中数组类型通常表示为 [size x element_type]
    return "[" + size + " x " + type.llvmType() + "]";
  }

  @Override
  public int alignment() {
    // 数组的对齐方式取决于其元素类型
    return type.alignment();
  }

  @Override
  public Type resolve() {
    return this;
  }

  @Override
  public String toString() {
    return type.toString() + "[" + size + "]";
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof ArrayType)) return false;
    return this.resolve().equals(((ArrayType) obj).resolve())
        && (this.getSize() == ((ArrayType) obj).getSize());
  }

  @Override
  public int hashCode() {
    return toString().hashCode();
  }
}
