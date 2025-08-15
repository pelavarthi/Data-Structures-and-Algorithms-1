// Name: Pranav Elavarthi
// Computing ID: rzg8qh@virginia.edu
// Resources Used: Posted private question on piazza about in order formatting that was answered by an instructor

/**
 * Trinary Search Tree Node. Binary Search Tree that stores duplicate values as middle children
 * @author Briana Morrison
 *
 */public class TrinarySTree {
    protected TreeNode root = null;     // root of tree
    private int size = 0;               // number of elements in tree
    
    /** inorder traversal public method, starts at root
     *
     * @return string containing the inorder traversal of tree (left subtree, root, middle subtree, right subtree)
     */
    public String getInOrder() {
        return getInOrder(root);
    }
    /* private recursive method for inorder traversal
       inorder traversal of tree (left subtree, root, middle subtree, right subtree)
     */
    private String getInOrder(TreeNode curNode) {
        // TODO: implement this method
        if (curNode == null) {
            return "";
        }
        return getInOrder(curNode.left) + curNode.data.toString() + " " + getInOrder(curNode.middle) + getInOrder(curNode.right);
    }

    /** insert Student s into the tree
     *
     * @param s - Student to be inserted
     */
    public void insert(Student s) {
        // TODO: implement this method
        if (root == null) {
            root = new TreeNode(s);
            size++;
            return;
        }
        Student inTree = find(s.getID());
        if (inTree == null) {
            insert(root, s);
            size++;
        }
    }

    /* private recursive insert method */
    private TreeNode insert(TreeNode curNode, Student s) {
        // TODO: implement this method
        if (curNode == null) {
            return new TreeNode(s);
        }
        if (s.compareTo(curNode.data) < 0) {
            curNode.left = insert(curNode.left, s);
        }
        else if (s.compareTo(curNode.data) > 0) {
            curNode.right = insert(curNode.right, s);
        }
        else if (!s.equals(curNode.data)) {
            curNode.middle = insert(curNode.middle, s);
        }
        return curNode;
    }

    /** returns size of tree
     *
     * @return number of elements in tree
     */
    public int getSize() { return size; }

    /** find a student based on ID
     *
     * @param id - id of student to be found
     * @return null if student with id is not found in tree, otherwise returns reference to found student
     */
    public Student find(long id) { return find(root, id);}

    /* private recursive find method */
    private Student find(TreeNode curNode, long id) {
        if(curNode == null) return null;
        else if (curNode.data.getID() == id) return curNode.data;
        Student found = null;
        if (curNode.left != null)
            found = find(curNode.left, id);
        if (curNode.middle != null && found == null)
            found = find(curNode.middle, id);
        if (curNode.right != null && found == null)
            found = find(curNode.right, id);

        return found;
    }    

}
