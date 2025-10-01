package type;

import java.util.*;

public class UnionType extends Type {
  private final String name;
  private final Map<String, Type> members; // 成员名 → 类型

  public UnionType(String name, Map<String, Type> members) {
    this.name = name;
    this.members = new LinkedHashMap<>(members);
  }

  public Type getMemberType(String m) {
    return members.get(m);
  }

  @Override
  public String llvmType() {
    return null; // 暂未实现 LLVM 类型转换
  }

  @Override
  public int alignment() {
    // 联合体的对齐方式通常取决于最大成员的对齐方式
    return members.values().stream()
        .mapToInt(Type::alignment)
        .max()
        .orElse(1); // 默认对齐为1
  }

  @Override
  public Type resolve() {
    return this;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof UnionType)) return false;
    return this.name.equals(((UnionType) o).name);
  }

  @Override
  public int hashCode() {
    return name.hashCode();
  }

  @Override
  public String toString() {
    return "union " + name;
  }
}
