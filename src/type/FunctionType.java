package type;

import java.util.*;

public class FunctionType extends Type {
  private final Type retType;
  private final List<Type> params;
  private final boolean isVariadic;

  public FunctionType(Type retType, List<Type> params, boolean isVariadic) {
    this.retType = retType;
    this.params = List.copyOf(params);
    this.isVariadic = isVariadic;
  }

  public Type getReturnType() {
    return retType;
  }

  public List<Type> getParameters() {
    return params;
  }
  
  public boolean isVariadic() {
    return isVariadic;
  }

  @Override
  public String llvmType() {
    StringBuilder sb = new StringBuilder();
    sb.append(retType.llvmType()).append(" (");
    for (int i = 0; i < params.size(); i++) {
      if (i > 0) sb.append(", ");
      sb.append(params.get(i).llvmType());
    }
    if (isVariadic) {
      if (!params.isEmpty()) sb.append(", ");
      sb.append("...");
    }
    sb.append(")");
    return sb.toString();
  }

  @Override
  public int alignment() {
    // 函数类型的对齐方式通常取决于返回值类型
    return retType.alignment();
  }

  @Override
  public Type resolve() {
    return this;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(retType).append(" (");
    for (int i = 0; i < params.size(); i++) {
      if (i > 0) sb.append(", ");
      sb.append(params.get(i));
    }
    if (isVariadic) {
      if (!params.isEmpty()) sb.append(", ");
      sb.append("...");
    }
    sb.append(")");
    return sb.toString();
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof FunctionType)) return false;
    FunctionType that = (FunctionType) o;
    return isVariadic == that.isVariadic
        && retType.equals(that.retType)
        && params.equals(that.params);
  }

  @Override
  public int hashCode() {
    return Objects.hash(retType, params, isVariadic);
  }
}
