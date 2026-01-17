public class BinarySearchTreeRecursion {

    class Node {
        int key;
        Node leftChild, rightChild;

        Node(int key) {
            this.key = key;
            leftChild = rightChild = null;
        }
    }

    private Node rootNode;

    public void insert(int key) {
        rootNode = insertRec(rootNode, key);
    }

    private Node insertRec(Node currentNode, int key) {
        if (currentNode == null)
            return new Node(key);

        if (key < currentNode.key)
            currentNode.leftChild = insertRec(currentNode.leftChild, key);
        else
            currentNode.rightChild = insertRec(currentNode.rightChild, key);

        return currentNode;
    }

    public boolean search(int key) {
        return searchRec(rootNode, key);
    }

    private boolean searchRec(Node currentNode, int key) {
        if (currentNode == null)
            return false;

        if (currentNode.key == key)
            return true;

        if (key < currentNode.key)
            return searchRec(currentNode.leftChild, key);
        else
            return searchRec(currentNode.rightChild, key);
    }

    public void delete(int key) {
        rootNode = deleteRec(rootNode, key);
    }

    private Node deleteRec(Node currentNode, int key) {
        if (currentNode == null)
            return null;

        if (key < currentNode.key)
            currentNode.leftChild = deleteRec(currentNode.leftChild, key);
        else if (key > currentNode.key)
            currentNode.rightChild = deleteRec(currentNode.rightChild, key);
        else {
            if (currentNode.leftChild == null && currentNode.rightChild == null)
                return null;

            if (currentNode.leftChild == null)
                return currentNode.rightChild;

            if (currentNode.rightChild == null)
                return currentNode.leftChild;

            int successorKey = findMin(currentNode.rightChild);
            currentNode.key = successorKey;
            currentNode.rightChild = deleteRec(currentNode.rightChild, successorKey);
        }
        return currentNode;
    }

    private int findMin(Node currentNode) {
        if (currentNode.leftChild == null)
            return currentNode.key;
        return findMin(currentNode.leftChild);
    }

    public int countNodes() {
        return countNodesRec(rootNode);
    }

    private int countNodesRec(Node currentNode) {
        if (currentNode == null)
            return 0;
        return 1 + countNodesRec(currentNode.leftChild)
                + countNodesRec(currentNode.rightChild);
    }

    public int countLeafNodes() {
        return countLeafRec(rootNode);
    }

    private int countLeafRec(Node currentNode) {
        if (currentNode == null)
            return 0;

        if (currentNode.leftChild == null && currentNode.rightChild == null)
            return 1;

        return countLeafRec(currentNode.leftChild)
                + countLeafRec(currentNode.rightChild);
    }

    public boolean isValidBST() {
        return isValidBSTRec(rootNode, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    private boolean isValidBSTRec(Node currentNode, int lowerBound, int upperBound) {
        if (currentNode == null)
            return true;

        if (currentNode.key <= lowerBound || currentNode.key >= upperBound)
            return false;

        return isValidBSTRec(currentNode.leftChild, lowerBound, currentNode.key) &&
                isValidBSTRec(currentNode.rightChild, currentNode.key, upperBound);
    }

    public int height() {
        return heightRec(rootNode);
    }

    private int heightRec(Node currentNode) {
        if (currentNode == null)
            return 0;
        return 1 + Math.max(heightRec(currentNode.leftChild),
                heightRec(currentNode.rightChild));
    }

    private void printLevel(Node currentNode, int level) {
        if (currentNode == null)
            return;

        if (level == 1)
            System.out.print(currentNode.key + " ");
        else {
            printLevel(currentNode.leftChild, level - 1);
            printLevel(currentNode.rightChild, level - 1);
        }
    }

    public void levelOrderTraversal() {
        int treeHeight = height();
        for (int level = 1; level <= treeHeight; level++) {
            printLevel(rootNode, level);
            System.out.println();
        }
    }

    public static void main(String[] args) {

        BinarySearchTreeRecursion tree = new BinarySearchTreeRecursion();

        tree.insert(33);
        tree.insert(12);
        tree.insert(76);
        tree.insert(56);
        tree.insert(38);
        tree.insert(40);
        tree.insert(80);

        System.out.println(tree.countNodes());
        System.out.println(tree.countLeafNodes());
        System.out.println(tree.isValidBST());

        tree.levelOrderTraversal();

        tree.delete(40);

        tree.levelOrderTraversal();
    }
}
