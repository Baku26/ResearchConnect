import java.io.FileNotFoundException

public class IndexTester {
  public static void main(String[]  args) {
    String filename = (args.length > 0) ? args[0] : "input.txt";

    try {
      IndexTree tree = newIndexTree(filename);
      tree.printIndex();
    }
    catch (FileNotFoundException e) {
      System.err.println("Error: could not find file" + filename + "'.");
    }

  } // end main
} // end class
