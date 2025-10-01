package type;

import java.util.*;

public class EnumType extends Type {
  private final String name;
  private final Map<String, Integer> values; // 枚举常量 → 整数

  public EnumType(String name, Map<String, Integer> values) {
    this.name = name;
    this.values = new LinkedHashMap<>(values);
  }

  public Integer getEnumValue(String constName) {
    return values.get(constName);
  }

  @Override
  public String llvmType() {
    return null; // not implemented yet
  }

  @Override
  public int alignment() {
    // 枚举类型的对齐方式通常是整数的对齐方式
    return Integer.BYTES; // 假设枚举值是整数
  }

  @Override
  public Type resolve() {
    return this;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof EnumType)) return false;
    return this.name.equals(((EnumType) o).name);
  }

  @Override
  public int hashCode() {
    return name.hashCode();
  }

  @Override
  public String toString() {
    return "enum " + name;
  }
}
