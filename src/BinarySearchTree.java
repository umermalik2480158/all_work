public class BinarySearchTree {

    class Node {
        int value;
        Node leftChild, rightChild;

        Node(int value) {
            this.value = value;
            leftChild = rightChild = null;
        }
    }

    private Node rootNode;

    public void insert(int value) {
        rootNode = insertRec(rootNode, value);
    }

    private Node insertRec(Node node, int value) {
        if (node == null)
            return new Node(value);

        if (value < node.value)
            node.leftChild = insertRec(node.leftChild, value);
        else
            node.rightChild = insertRec(node.rightChild, value);

        return node;
    }

    public boolean search(int target) {
        return searchRec(rootNode, target);
    }

    private boolean searchRec(Node node, int target) {
        if (node == null)
            return false;

        if (node.value == target)
            return true;

        if (target < node.value)
            return searchRec(node.leftChild, target);
        else
            return searchRec(node.rightChild, target);
    }

    public void inorder() {
        inorderRec(rootNode);
        System.out.println();
    }

    private void inorderRec(Node node) {
        if (node == null)
            return;
        inorderRec(node.leftChild);
        System.out.print(node.value + " ");
        inorderRec(node.rightChild);
    }

    public void preorder() {
        preorderRec(rootNode);
        System.out.println();
    }

    private void preorderRec(Node node) {
        if (node == null)
            return;
        System.out.print(node.value + " ");
        preorderRec(node.leftChild);
        preorderRec(node.rightChild);
    }

    public void postorder() {
        postorderRec(rootNode);
        System.out.println();
    }

    private void postorderRec(Node node) {
        if (node == null)
            return;
        postorderRec(node.leftChild);
        postorderRec(node.rightChild);
        System.out.print(node.value + " ");
    }

    public int findMin() {
        Node current = rootNode;
        while (current.leftChild != null)
            current = current.leftChild;
        return current.value;
    }

    public int findMax() {
        Node current = rootNode;
        while (current.rightChild != null)
            current = current.rightChild;
        return current.value;
    }

    public int height() {
        return heightRec(rootNode);
    }

    private int heightRec(Node node) {
        if (node == null)
            return 0;
        return 1 + Math.max(heightRec(node.leftChild), heightRec(node.rightChild));
    }

    public int countLeafNodes() {
        return countLeafRec(rootNode);
    }

    private int countLeafRec(Node node) {
        if (node == null)
            return 0;

        if (node.leftChild == null && node.rightChild == null)
            return 1;

        return countLeafRec(node.leftChild) + countLeafRec(node.rightChild);
    }

    public void delete(int target) {
        rootNode = deleteRec(rootNode, target);
    }

    private Node deleteRec(Node node, int target) {
        if (node == null)
            return null;

        if (target < node.value)
            node.leftChild = deleteRec(node.leftChild, target);
        else if (target > node.value)
            node.rightChild = deleteRec(node.rightChild, target);
        else {
            if (node.leftChild == null)
                return node.rightChild;
            if (node.rightChild == null)
                return node.leftChild;

            node.value = findMinRec(node.rightChild);
            node.rightChild = deleteRec(node.rightChild, node.value);
        }
        return node;
    }

    private int findMinRec(Node node) {
        while (node.leftChild != null)
            node = node.leftChild;
        return node.value;
    }

    public static void main(String[] args) {

        BinarySearchTree tree = new BinarySearchTree();

        int[] numbers = {2,33,66,32,4,89,3,7};

        for (int num : numbers)
            tree.insert(num);

        tree.inorder();
        tree.preorder();
        tree.postorder();
        System.out.println(tree.search(4));
        System.out.println(tree.findMin());
        System.out.println(tree.findMax());
        System.out.println(tree.height());
        System.out.println(tree.countLeafNodes());
        tree.delete(89);
        tree.inorder();
    }
}
