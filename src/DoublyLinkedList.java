public class DoublyLinkedList {

    private Node start;
    private Node end;

    private class Node {
        int value;
        Node next;
        Node previous;

        Node(int value) {
            this.value = value;
        }
    }

    public void addFirst(int value) {
        Node newNode = new Node(value);
        if (start == null) {
            start = end = newNode;
            return;
        }
        newNode.next = start;
        start.previous = newNode;
        start = newNode;
    }

    public void addLast(int value) {
        Node newNode = new Node(value);
        if (start == null) {
            start = end = newNode;
            return;
        }
        end.next = newNode;
        newNode.previous = end;
        end = newNode;
    }

    public void deleteFirst() {
        if (start == null) return;
        if (start == end) {
            start = end = null;
            return;
        }
        start = start.next;
        start.previous = null;
    }

    public void deleteLast() {
        if (start == null) return;
        if (start == end) {
            start = end = null;
            return;
        }
        end = end.previous;
        end.next = null;
    }

    public void deleteByValue(int value) {
        if (start == null) return;

        if (start.value == value) {
            deleteFirst();
            return;
        }

        Node current = start;
        while (current != null && current.value != value) {
            current = current.next;
        }

        if (current == null) return;

        if (current == end) {
            deleteLast();
            return;
        }

        current.previous.next = current.next;
        current.next.previous = current.previous;
    }

    public void deleteAfterValue(int value) {
        Node current = start;
        while (current != null && current.value != value) {
            current = current.next;
        }

        if (current == null || current.next == null) return;

        if (current.next == end) {
            deleteLast();
            return;
        }

        current.next = current.next.next;
        current.next.previous = current;
    }

    public void deleteBeforeValue(int value) {
        Node current = start;
        while (current != null && current.value != value) {
            current = current.next;
        }

        if (current == null || current.previous == null) return;

        if (current.previous == start) {
            deleteFirst();
            return;
        }

        current.previous = current.previous.previous;
        current.previous.next = current;
    }

    public void printForward() {
        Node current = start;
        while (current != null) {
            System.out.print(current.value + " ⇆ ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void printBackward() {
        Node current = end;
        while (current != null) {
            System.out.print(current.value + " ⇆ ");
            current = current.previous;
        }
        System.out.println("null");
    }

    public int search(int target) {
        Node current = start;
        int position = 0;
        while (current != null) {
            if (current.value == target)
                return position;
            current = current.next;
            position++;
        }
        return -1;
    }

    public void reverseDLL() {
        Node current = start;
        Node tempNode = null;

        while (current != null) {
            tempNode = current.previous;
            current.previous = current.next;
            current.next = tempNode;
            current = current.previous;
        }

        if (tempNode != null) {
            start = tempNode.previous;
        }

        Node swap = start;
        start = end;
        end = swap;
    }

    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.addFirst(12);
        dll.addFirst(5);
        dll.addLast(7);
        dll.addLast(9);
        dll.printForward();
        dll.printBackward();
        dll.deleteFirst();
        dll.printForward();
        dll.deleteLast();
        dll.printForward();
        dll.deleteByValue(5);
        dll.printForward();
        dll.addLast(88);
        dll.addLast(90);
        dll.printForward();
        dll.deleteAfterValue(5);
        dll.printForward();
        dll.deleteBeforeValue(5);
        dll.printForward();
        System.out.println(dll.search(90));
        dll.reverseDLL();
        dll.printForward();
    }
}
