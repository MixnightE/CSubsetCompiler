package type;

import java.util.*;

/** 简单的符号表，维护一个作用域栈，每个作用域都是一个 Map。 Key: 变量名（或类型名） Value: 它对应的 Type 对象 */
public class SymbolTable {

  public class VarInfo {
    public final String name;
    public final Type type;
    public final int level;

    public VarInfo(String name, Type type, int level) {
      this.name = name;
      this.type = type;
      this.level = level;
    }

    public boolean isGlobal() {
      return level == 1; // global scope
    }

    @Override
    public String toString() {
      return "{name='" + name + '\'' + ", type=" + type + '}';
    }
  }
  // top of queue is now scope
  private final Deque<Map<String, VarInfo>> scopes = new ArrayDeque<>();
  private final Map<String, Integer> nameCount = new HashMap<>();
  private final Map<String, VarInfo> irMap = new HashMap<>(); // IR variable name to VarInfo

  public SymbolTable() {
    // global scope
    enterScope();
  }

  // generate a new variable name for LLVM IR
  private String newVar(String name, int level) {
    nameCount.put(name, nameCount.getOrDefault(name, 0) + 1);
    return (level == 1 ? '@' : '%') + name + nameCount.getOrDefault(name, 0);
  }

  /** enter new scope（function, if, while...） */
  public void enterScope() {
    scopes.push(new HashMap<>());
  }

  /** exit this scope */
  public void exitScope() {
    if (scopes.size() > 1) {
      scopes.pop();
    } else {
      throw new IllegalStateException("Cannot exit global scope");
    }
  }

  /**
   * @return true if inserted; false if name already existed in this scope
   */
  public boolean insert(String name, Type type) {
    Map<String, VarInfo> current = scopes.peek();
    if (current.containsKey(name)) {
      return false;
    }
    String irName = newVar(name, scopes.size());
    VarInfo info = new VarInfo(irName, type, scopes.size());
    current.put(name, info);
    irMap.put(irName, info);
    // dump();
    return true;
  }

  /**
   * find variable name from in to out
   *
   * @return Type; null while cannot find
   */
  public Type lookup(String name) {
    for (Map<String, VarInfo> scope : scopes) {
      if (scope.containsKey(name)) {
        return scope.get(name).type;
      }
    }
    return null;
  }

  /**
   * find variable name in global scope
   *
   * @return Type; null while cannot find
   */
  public Type findGlobal(String name) {
    Map<String, VarInfo> globalScope = scopes.getLast();
    if (globalScope.containsKey(name)) {
      return globalScope.get(name).type;
    }
    return null;
  }

  public VarInfo getInfo(String name) {
    for (Map<String, VarInfo> scope : scopes) {
      if (scope.containsKey(name)) {
        return scope.get(name);
      }
    }
    return null; // not found
  }

  public VarInfo getInfoByIRName(String name) {
    return irMap.get(name);
  }

  public int size() {
    return scopes.size();
  }

  /** for debug, print all information in symbol table */
  public void dump() {
    System.err.println("=== SymbolTable Dump ===");
    int level = scopes.size();
    for (Map<String, VarInfo> scope : scopes) {
      System.err.printf("Scope level %d: %s%n", level--, scope);
    }
    System.err.println("========================");
  }
}
