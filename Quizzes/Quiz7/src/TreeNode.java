import java.util.Objects;

/**
 * Trinary Search Tree Node. Contains the data in this node, and pointers to left, middle and right children
 * @author CS2100 Team
 *
 */

public class TreeNode{
    // Every TreeNode has a left, middle and right reference (pointer), and a Student data item (currently null)
    protected TreeNode left = null;
    protected TreeNode right = null;
    protected TreeNode middle = null;
    protected Student data = null;

    // Constructor that creates a node with Student data
    public TreeNode(Student data) { // Constructor
        this.data = data;
    }

}
