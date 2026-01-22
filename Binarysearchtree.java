import java.util.*;

public class BST {

    // 1. Node class
    class Node {
        int value;
        Node left, right;

        Node(int value) {
            this.value = value;
            left = right = null;
        }
    }

    private Node root;

    // 2. Insert (recursive)
    public void insert(int value) {
        root = insertRec(root, value);
    }

    private Node insertRec(Node root, int value) {
        if (root == null)
            return new Node(value);
        if (value < root.value)
            root.left = insertRec(root.left, value);
        else
            root.right = insertRec(root.right, value);
        return root;
    }

    // 3. Search (recursive)
    public boolean search(int value) {
        return searchRec(root, value);
    }

    private boolean searchRec(Node root, int value) {
        if (root == null)
            return false;
        if (root.value == value)
            return true;
        if (value < root.value)
            return searchRec(root.left, value);
        else
            return searchRec(root.right, value);
    }

    // 4. Delete (all 3 cases)
    public void delete(int value) {
        root = deleteRec(root, value);
    }

    private Node deleteRec(Node root, int value) {
        if (root == null)
            return null;

        if (value < root.value)
            root.left = deleteRec(root.left, value);
        else if (value > root.value)
            root.right = deleteRec(root.right, value);
        else {
            // Case 1: No child
            if (root.left == null && root.right == null)
                return null;
            // Case 2: One child
            if (root.left == null)
                return root.right;
            if (root.right == null)
                return root.left;
            // Case 3: Two children
            int successorValue = findMin(root.right);
            root.value = successorValue;
            root.right = deleteRec(root.right, successorValue);
        }
        return root;
    }

    // Helper: Find min value
    private int findMin(Node root) {
        while (root.left != null)
            root = root.left;
        return root.value;
    }

    // Helper: Find max value
    private int findMax(Node root) {
        while (root.right != null)
            root = root.right;
        return root.value;
    }

    // 5. Count total nodes
    public int countNodes() {
        return countNodesRec(root);
    }

    private int countNodesRec(Node root) {
        if (root == null)
            return 0;
        return 1 + countNodesRec(root.left) + countNodesRec(root.right);
    }

    // 6. Count leaf nodes
    public int countLeafNodes() {
        return countLeafRec(root);
    }

    private int countLeafRec(Node root) {
        if (root == null)
            return 0;
        if (root.left == null && root.right == null)
            return 1;
        return countLeafRec(root.left) + countLeafRec(root.right);
    }

    // 7. Validate BST
    public boolean isValidBST() {
        return isValidBSTRec(root, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isValidBSTRec(Node root, int min, int max) {
        if (root == null)
            return true;
        if (root.value <= min || root.value >= max)
            return false;
        return isValidBSTRec(root.left, min, root.value) &&
               isValidBSTRec(root.right, root.value, max);
    }

    // 8. Height of tree
    public int height() {
        return heightRec(root);
    }

    private int heightRec(Node root) {
        if (root == null)
            return 0;
        return 1 + Math.max(heightRec(root.left), heightRec(root.right));
    }

    // 9. Level order traversal
    private void printLevel(Node root, int remainingDepth) {
        if (root == null)
            return;
        if (remainingDepth == 1)
            System.out.print(root.value + " ");
        else {
            printLevel(root.left, remainingDepth - 1);
            printLevel(root.right, remainingDepth - 1);
        }
    }

    public void levelOrderTraversal() {
        int h = height();
        for (int i = 1; i <= h; i++) {
            printLevel(root, i);
            System.out.println();
        }
    }

    // 10a. Inorder Traversal (Left, Root, Right)
    public void inorderTraversal() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node root) {
        if (root == null)
            return;
        inorderRec(root.left);
        System.out.print(root.value + " ");
        inorderRec(root.right);
    }

    // 10b. Preorder Traversal (Root, Left, Right)
    public void preorderTraversal() {
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node root) {
        if (root == null)
            return;
        System.out.print(root.value + " ");
        preorderRec(root.left);
        preorderRec(root.right);
    }

    // 10c. Postorder Traversal (Left, Right, Root)
    public void postorderTraversal() {
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(Node root) {
        if (root == null)
            return;
        postorderRec(root.left);
        postorderRec(root.right);
        System.out.print(root.value + " ");
    }

    // Main method: Testing everything
    public static void main(String[] args) {
        BST tree = new BST();

        // Insert nodes
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        System.out.println("Total Nodes: " + tree.countNodes());
        System.out.println("Leaf Nodes: " + tree.countLeafNodes());
        System.out.println("Valid BST: " + tree.isValidBST());

        System.out.println("\nInorder Traversal:");
        tree.inorderTraversal();

        System.out.println("Preorder Traversal:");
        tree.preorderTraversal();

        System.out.println("Postorder Traversal:");
        tree.postorderTraversal();

        System.out.println("Level Order Traversal:");
        tree.levelOrderTraversal();

        // Delete node with two children
        tree.delete(50);
        System.out.println("\nAfter Deleting 50:");
        System.out.println("Inorder Traversal:");
        tree.inorderTraversal();

        System.out.println("Minimum value: " + tree.findMin(tree.root));
        System.out.println("Maximum value: " + tree.findMax(tree.root));
    }
    }
