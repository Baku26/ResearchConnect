
package researchconnect;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.StringTokenizer; 
import java.util.List;

public class IndexTree {
	
	// inner word class representing a unique word 
/** 
*construct a word object for its first occurance 
*
* @param w the word String 
* @param line the number of the first occurance
*/

	private static class Word implements Comparable<Word> {
		private String w;
		private int count;
		private ArrayList<Integer> lines;
		
		public Word(String w, int line) {
			this.w = w;
			this.count = 1;
			this.lines = new ArrayList<>();
			this.lines.add(line);
			
		}
 		
	/** 
    * increment the occurance count and records the number if its not listed
    *
     *@param line the number where the word appeared 
*/

	public void addOccurrence(int line) {
		count++;
// only add the line number if it not already in the line

		if(!lines.contains(line)) {
			lines.add(line);
			
		}
	}

/**
*compare this word alphabetcally to another word
*
*@param other the other word to compare against
*@return a negative integer, zero or positive integer as this word alphabetically less then, 
* equal to or greater than the other
*/

@Override
	public int compareTo(Word other) {
		return this.w.compareTo(other.w);
	/**
    * returns a formatted string to represent of the word
     * count and line numbers 
     * @return formated string happy(5): 1,5,15,20
     */

	
}
	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(w).append("(").append(count).append("):)");
		for(int i = 0; i < lines.size(); i++) {
			sb.append(lines.get(i));
			if(i < lines.size() - 1) {
				sb.append(",");
			}
		}
		return sb.toString();
		
	}
} // word class ends here
/** searches the tree for an item matching the target
*
*@param target the item to search for
*@return the matching item from the tree or null of not found
*/
	public E find(E target) {
		return find(root, target);
	}
	// recurisve helper method to locate the target in a subtree
	privte E find(Node<E> localRoot, E Target) {
		if(localRoot == null) {
			return null;
		}
		int compResult = target.compareTo(localRoot.data);
		if(compResult == 0) {
			return localRoot.data;
		}
		else if (compResult < 0) {
			return find(localRoot.left, target);
		}
		else {
			return find(localRoot.right, target);
		}
			
			

   // instance variable for the binary search tree
private BinarySearchTree<Word> index;

//constructor reads file and populates at the index
public IndexTree(String filename) throws FileNotFoundException {
	index = new BinarySearchTree<>();
	
	try(Scanner fileScanner = new Scanner(new File(filename))) {
			int lineNumber = 1;
			while(fileScanner.hasNextLine()) {
            
			String line = fileScanner.nextLine();
			StringTokenizer tokenizer = new StringTokenizer(line);
			
			while(tokenizer.hasMoreTokens()) {
				String token = tokenizer.nextToken().toLowerCase();
                String cleanWord = stripNonLetters(token);
    //ignore tokens that contained only numbers or puncuation 
				if(!cleanWord.isEmpty()) {
                addRecord(cleanWord, lineNumber);
			}
		}
           lineNumber++;
    } 
    
  }
			catch(FileNotFoundException e) {
			System.err.println("Error: file not found " + filename );
				}
fileScanner.close();

}

//Helper method (Extra Credit) to remove punctuation 
// and special characters
private String stripNonLetters(String token) {
StringBuilder cleaned = new StringBuilder();
for(int i = 0; i < token.length(); i++) {
char ch = token.charAt(i);
if(Character.isLetter(ch)) {
cleaned.append(ch);

}
}
return cleaned.toString();
}


/**
* adds a word occurence to the index updating an exisiting 
* record or creating a new one 
*@param w the word to record 
*@param line the line number on which the word appeared 
*/
	
public void addRecord(String w, int line) {
	Word target = new Word(w, line);
	Word existing = index.find(target);
	
	if(existing != null) {
		existing.addOccurrence(line);
	
		}
	else {
		index.add(target); // checking the BST uses .add or .insert
		
	}

}
//prints the index alphabetically via in order traversal 
public void printIndex() {
	index.printOrderedData();
}
}  // ends class 
