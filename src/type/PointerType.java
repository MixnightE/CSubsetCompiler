package type;

public class PointerType extends Type {
  private final Type type;

  public PointerType(Type t) {
    this.type = t;
  }

  public Type getInnerType() {
    return type;
  }

  @Override
  public String llvmType() {
    return type.llvmType() + "*";
  }

  @Override
  public int alignment() {
    return 8; // pointer 大小就是 8 字節 (假设是 64 位系统)
  }

  @Override
  public Type resolve() {
    return this;
  }

  @Override
  public String toString() {
    return type.toString() + "*";
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof PointerType)) return false;
    return this.toString().equals(obj.toString());
  }

  @Override
  public int hashCode() {
    return (type.toString() + "*").hashCode();
  }
}
