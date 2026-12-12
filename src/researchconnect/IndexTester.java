package researchconnect;
import java.io.FileNotFoundException;

/**
* test program that builds an index tree from a text
* and prints the index
  */

public class IndexTester {
  public static void main(String[]  args) {
    String filename = (args.length > 0) ? args[0] : "input.txt";

    try {
      IndexTree tree = new IndexTree(filename);
      tree.printIndex();
    }
    catch (FileNotFoundException e) {
      System.err.println("Error: could not find file" + filename + "'.");
    }

  } // end main
} // end class
