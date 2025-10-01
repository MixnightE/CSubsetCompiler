package type;

import java.util.*;

public class StructType extends Type {
  private final String name;
  private final Map<String, Type> fields; // 字段名 → 类型

  public StructType(String name, Map<String, Type> fields) {
    this.name = name;
    this.fields = new LinkedHashMap<>(fields);
  }

  public Type getFieldType(String fld) {
    return fields.get(fld);
  }

  @Override
  public String llvmType() {
    return null; // 暂未实现 LLVM 类型转换
  }

  @Override
  public int alignment() {
    // 结构体的对齐方式通常取决于最大字段的对齐方式
    return fields.values().stream()
        .mapToInt(Type::alignment)
        .max()
        .orElse(1); // 默认对齐为 1 字节
  }

  @Override
  public Type resolve() {
    return this;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof StructType)) return false;
    StructType other = (StructType) o;
    // 只有名字相同或者字段完全相同才算等同
    return this.name.equals(other.name);
  }

  @Override
  public int hashCode() {
    return name.hashCode();
  }

  @Override
  public String toString() {
    return "struct " + name;
  }
}
