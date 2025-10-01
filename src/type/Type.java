package type;

public abstract class Type {
  public Type resolve() {
    return this;
  }

  public abstract String llvmType();

  @Override
  public abstract String toString();

  @Override
  public abstract boolean equals(Object obj);

  @Override
  public abstract int hashCode();

  public abstract int alignment();
}
