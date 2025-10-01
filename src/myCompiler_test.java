

import grammar.runtime.myCompilerLexer;
import grammar.runtime.myCompiler;
import java.io.File;
import java.io.FileOutputStream;
import org.antlr.v4.runtime.*;

public class myCompiler_test {
  public static void main(String[] args) throws Exception {
    String filename;
    if (args.length != 2) // for test
      throw new Exception("Usage: java myCompiler_test <input file> <output file>");
    else 
      filename = args[0];
    CharStream input = CharStreams.fromFileName(filename);
    myCompilerLexer lexer = new myCompilerLexer(input);
    CommonTokenStream tokens = new CommonTokenStream(lexer);
    myCompiler parser = new myCompiler(tokens);
    // parser.setTrace(true);
    parser.program();
    String ir = parser.getIR();
    if (ir == null) {
      System.out.println("No IR generated.");
    } else {
      System.out.println("Generated IR.");
    }
    FileOutputStream fos = new FileOutputStream(args[1]);
    fos.write(ir.getBytes());
    fos.close();
    System.out.println("IR written to " + args[1]);
  }
}
