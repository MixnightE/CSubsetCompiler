package type;

// 支持 typedef、struct 名稱、用戶自定義別名

public class AliasType extends Type {
  private final String name;
  private final Type realType;

  public AliasType(String name, Type realType) {
    this.name = name;
    this.realType = realType;
  }

  public String getName() {
    return name;
  }

  public Type getRealType() {
    return realType;
  }

  @Override
  public String llvmType() {
    // 暫未支持
    return null;
  }

  @Override
  public int alignment() {
    // 返回别名的实际类型的对齐方式
    return realType.alignment();
  }

  @Override
  public Type resolve() {
    // 递归展开所有别名
    return realType.resolve();
  }

  @Override
  public String toString() {
    return name; // 或者 name + "→" + realType
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (!(obj instanceof AliasType)) return false;
    // 比较展开后的底层类型
    return this.resolve().equals(((AliasType) obj).resolve());
  }

  @Override
  public int hashCode() {
    return resolve().hashCode();
  }
}
