
package researchconnect;

import java.util.ArrayList;
import java.util.List;

import binarytree.BinaryTree2.Node;

/**
 * A binary search tree: extends BinaryTree2 and implements the SearchTree
 * interface, ordering elements using their natural ordering (compareTo()).
 * 
 **/
public class BinarySearchTree<E extends Comparable<E>> extends BinaryTree2<E>
implements SearchTree<E> {

/** Construct an empty binary search tree. */
public BinarySearchTree() {
super();
}

// 
/**
* Insert item where it belongs in the tree, using compareTo() at each
* node to decide whether to go left or right.
* Hint: write a private recursive helper method
*   private Node<E> add(Node<E> localRoot, E item)
* that returns the (possibly new) local root of the subtree after
* inserting item into it. add() itself must return a boolean (not a
* Node<E>), so you'll need some other way for the helper to report
* back whether it actually inserted something (an instance field is
* one option, but not the only one).
* @param item The item to be inserted
* @return true if the item is inserted, false if the
*         item was already in the tree.
*/
protected boolean addReturn;

public boolean add(E item) {
	root = add(root, item);
	return addReturn;
	
}
/**
 * returns the values inside the tree in sorted order
 * as a list
 * @return a list contains all elements in sorted order 
 * 
 */
public List<E> inorderList() {
	List<E> result = new ArrayList<>();
	inorderList(root, result);
	return result;
	
	
}
// recursive helper for in order list 
//@param local root the root of the current subtree
//@param result the list accumulating elements in sorted order

private void inorderList(Node<E> localRoot, List<E> result) {
if(localRoot == null) {
	return;
}
inorderList(localRoot.left, result);
result.add(localRoot.data);
inorderList(localRoot.right, result);


}

/**
 * 
 * @param localRoot
 * @param item
 * @return in sorted order every v value in the tree
 * with low <= v  <= high 
 * @Param high the upper bound inclusive 
 * @param lower bound inclusive 
 * @return a sorted list of values with low and high
 */

public List<E> rangeSearch(E low, E high) {
	List<E> result = new ArrayList<>();
	rangeSearch(root, low, high, result);
	return result;
}

private void rangeSearch(Node<E> localRoot, E low, E high, List<E> result) {
	if(localRoot == null ) {
		return;
	}
	int compLow = low.compareTo(localRoot.data);
	int compHigh = high.compareTo(localRoot.data);
	
	// if low < localroot.data the left subtree could 
	// hold values 
	
	if(compLow < 0) {
	rangeSearch(localRoot.left, low, high, result);
		
	}
	if(compLow <= 0 && compHigh >= 0) {
		result.add(localRoot.data);
	}
	// if high > localroot.data the right subtree could 
		// hold values
	if(compHigh > 0) {
		rangeSearch(localRoot.right, low, high, result);
	}
	
}

private Node<E> add(Node<E> localRoot, E item) {
	if(localRoot == null) {
		//base case : found the insertion spot
		addReturn = true;
		return new Node<>(item);
		
	}
	int compResult = item.compareTo(localRoot.data);
	if(compResult == 0) {
	// duplicate item do not insert
	addReturn = false;
	return localRoot;
	
} 
	else if (compResult < 0) {
		// item is smaller insert into the left subtree
		localRoot.left = add(localRoot.left, item);
		return localRoot;
		
	}
	else {
		// item is larger insert into the right subtree
		localRoot.right = add(localRoot.right, item);
		return localRoot;
	}
	}
	


// 
/**
* Find an object in the tree. Use compareTo() at each node to decide
* whether the target is here, to the left, or to the right, and
* consider using recursion (or, if you prefer, a loop).
* @param target The item being sought
* @return A reference to the object in the tree that compares
*         equal as determined by compareTo to the target. If not found
*         null is returned.
*/
@Override
public E find(E target) {
	return find(root, target);
	
}
private E find(Node<E> localRoot, E target) {
	if(localRoot == null) {
return null;
 }
	int compResult = target.compareTo(localRoot.data);
	if(compResult == 0) {
		// return the data that is stored inside the tree node
		return localRoot.data;
		
	}
	else if (compResult < 0) {
		return find(localRoot.left, target);
		
		
	}
	else {
		return find(localRoot.right, target);
		
		
	}
}

/**
* Determine if an item is in the tree. Provided for you -- it simply
* calls find(), which you write above.
* @param target Item being sought in tree
* @return true If the item is in the tree, false otherwise
*/


public boolean contains(E target) {
return find(target) != null;
}

// 
/**
* Removes target from tree, maintaining the binary-search-tree
* property. Three cases to handle, simplest to hardest:
*  -- The node is a leaf: just remove it.
*  -- The node has one child: splice that child into the node's place.
*  -- The node has two children: find its inorder successor (the
*     smallest value in its right subtree), copy that value into the
*     node being removed, then recursively delete the successor from
*     the right subtree -- where it is guaranteed to have at most one
*     child, so that recursive call lands in one of the two simpler
*     cases above.
* @param target Item to be removed
* @return A reference to the object in the tree that compares
* equal as determined by compareTo to the target. If not found
* null is returned.
* @post target is not in the tree
*/

protected E deleteReturn;
public E delete(E target) {
	root = delete(root, target);
	return deleteReturn;
	


}
private Node<E> delete(Node<E> localRoot, E target) {
	if(localRoot == null) {
		deleteReturn = null;
		return localRoot;
	}
	int compResult = target.compareTo(localRoot.data);
	if(compResult < 0) {
		localRoot.left = delete(localRoot.left, target);
		return localRoot;
		
	}
	else if (compResult > 0) {
		localRoot.right = delete(localRoot.right, target);
		return localRoot;
		
	}
	else {
		// target has been found and save the object in 
		//the tree before alternating the node
		deleteReturn = localRoot.data;
		
		if(localRoot.left == null) {
			// leaf (right is null) or only has right child
			return localRoot.right;
		}
		else if(localRoot.right == null) {
			//only has left child
			return localRoot.left;
		}
		else {
			// two children find the inorder successor 
			//left most node in the right subtree
			Node<E> successor = localRoot.right;
			while(successor.left != null) {
				successor = successor.left;
			}
	//copying successor value into this node
			localRoot.data = successor.data;
			//recursively delete the successor from the right subtree 
			// losing delete return
			
			E savedReturn = deleteReturn;
			localRoot.right = delete(localRoot.right, successor.data);
			deleteReturn = savedReturn;
			
			return localRoot;
		}
		
	}
}

/**
*
* @param target Item to be removed
* @return true if the object was in the tree, false otherwise
* @post target is not in the tree
*/
public boolean remove(E target) {
return delete(target) != null;
}
}
