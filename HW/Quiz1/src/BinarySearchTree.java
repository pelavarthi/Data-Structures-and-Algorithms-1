// Name: Laksith Mageshkumar
// Computing ID: mhn6an
// Homework Name: BinaryTree
// Resources used: None

package tree;

public class BinarySearchTree<T extends Comparable<T>> extends BinaryTree<T> implements Tree<T>{

    @Override
    public void insert(T data) {
        this.root = insert(data, root);
    }

    /**
     * Helper method for inserting recursively
     * @param data
     * @param curNode
     * @return a reference to the new root of the subtree
     */
    protected TreeNode<T> insert(T data, TreeNode<T> curNode) {
        //TODO: Implement this method
        // If we've reached a null node, create a new node with the data
        if (curNode == null) {
            return new TreeNode<T>(data);
        }

        // Compare the data to the current node
        int compareResult = data.compareTo(curNode.data);

        // If data is less than current node, go left
        if (compareResult < 0) {
            curNode.left = insert(data, curNode.left);
        }
        // If data is greater than current node, go right
        else if (compareResult > 0) {
            curNode.right = insert(data, curNode.right);
        }
        // If data equals current node, ignore duplicate (do nothing)

        // Return the subtree
        return curNode;
    }


    /**
     * Returns a boolean (true of false) if the element was found in a BST
     */
    @Override
    public boolean find(T data) {
        return find(data, root);
    }

    // Helper method
    private boolean find(T data, TreeNode<T> curNode) {
        //TODO: Implement this method

        // If we've reached a null node, data is not in the tree
        if (curNode == null) {
            return false;
        }

        // Compare the data to the current node
        int compareResult = data.compareTo(curNode.data);

        // If data equals current node, we found the data
        if (compareResult == 0) {
            return true;
        }
        // If data is less than current node, search left subtree
        else if (compareResult < 0) {
            return find(data, curNode.left);
        }
        // If data is greater than current node, search right subtree
        else {
            return find(data, curNode.right);
        }
    }

    /**
     * Returns the max item in the given subtree
     */
    public T findMax() {
        return findMax(this.root);
    }

    // Helper method
    private T findMax(TreeNode<T> curNode) {
        //TODO: Implement this method

        // If empty tree, return null
        if (curNode == null) {
            return null;
        }

        // In a BST, the maximum value is the rightmost node so keep going right until we can't go any further
        if (curNode.right == null) {
            return curNode.data;
        }

        return findMax(curNode.right);
    }

    //-----------------------------------------------------------------------------
    //THE METHOD BELOW IS PARTIALLY IMPLEMENTED
    //YOU NEED TO COMPLETE THE IMPLEMENTATION
    //-----------------------------------------------------------------------------

    @Override
    public void remove(T data) {
        this.root = remove(data, root); // Call remove at the root of the tree
    }

    protected TreeNode<T> remove(T data, TreeNode<T> curNode) {
        /* Note the use of compareTo() in the solution! */

        // first check if the node to be inserted is null, if so return the node
        if(curNode == null) return curNode;


            // if item I want to remove is smaller than the data of the current node...
        else if (data.compareTo(curNode.data) < 0) {
            // recursively call remove on LEFT subtree
            /* TODO: insert code here */
            curNode.left = remove(data, curNode.left);

        }
        // if item I want to remove is larger than the data of the current node...
        else if (data.compareTo(curNode.data) > 0) {
            // recursively call remove on RIGHT subtree
            /* TODO: insert code here */
            curNode.right = remove(data, curNode.right);

        }
        /* Found item to remove, time to remove */
        else {
            /* Case 1: node is a leaf, return null */
            if (curNode.left == null && curNode.right == null) {
                return null;
            }
            /* Case 2A: else if node only has a left child, then return left child */
            else if (curNode.left != null && curNode.right == null) {
                return curNode.left;
            }
            /* Case 2B: else if node only has a right child, then return right child */
            else if (curNode.right != null && curNode.left == null) {
                return curNode.right;
            }
            //Case 3: else (node has 2 children) so:
            //UNCOMMENT CODE BELOW AND PUT IN APPROPRIATE SPOT
            else {
                T toDel = findMax(curNode.left);  // find inorder predecessor (max of left child)
                curNode.data = toDel;          // copy value from inorder predecessor to node
                curNode.left = remove(toDel, curNode.left);  // delete the inorder predecessor
                return curNode;
            }
        }
        return curNode;
    }
    /*Creates a new distinct copy of this BinarySearchTree and
    returns a new BinarySearchTree that is a copy of this tree
     */
    public BinarySearchTree<T> copy() {
        BinarySearchTree<T> newTree = new BinarySearchTree<>();

        // If the tree is empty, return an empty tree
        if (root == null) {
            return newTree;
        }

        // Use in-order traversal to insert all elements in the same order as the original tree
        copyInOrder(root, newTree);

        return newTree;
    }

    // Helper method to traverse the tree in-order and insert elements into the new tree
    private void copyInOrder(TreeNode<T> node, BinarySearchTree<T> newTree) {
        if (node != null) {
            copyInOrder(node.left, newTree);
            newTree.insert(node.data);
            copyInOrder(node.right, newTree);
        }
    }

}