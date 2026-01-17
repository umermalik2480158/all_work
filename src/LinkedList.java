import java.util.Scanner;

public class LinkedList {

    class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
            this.next = null;
            length++;
        }
    }

    private Node start;
    private int length;

    LinkedList() {
        start = null;
        length = 0;
    }

    public void addFirst(int value) {
        Node newNode = new Node(value);
        newNode.next = start;
        start = newNode;
    }

    public void addLast(int value) {
        Node newNode = new Node(value);

        if (start == null) {
            start = newNode;
            return;
        }

        Node current = start;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void removeFirst() {
        if (start == null) {
            System.out.println("List is empty");
            return;
        }
        start = start.next;
        length--;
    }

    public void removeLast() {
        if (start == null) {
            System.out.println("List is empty");
            return;
        }

        if (start.next == null) {
            start = null;
            length--;
            return;
        }

        Node current = start;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
        length--;
    }

    public void printList() {
        Node current = start;
        while (current != null) {
            System.out.print(current.value + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public int getSize() {
        return length;
    }

    public int searchElement(int target) {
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

    public void deleteGreaterThan(int threshold) {
        while (start != null && start.value > threshold) {
            start = start.next;
            length--;
        }

        Node current = start;
        while (current != null && current.next != null) {
            if (current.next.value > threshold) {
                current.next = current.next.next;
                length--;
            } else {
                current = current.next;
            }
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        LinkedList list = new LinkedList();

        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            list.addLast(scanner.nextInt());
        }

        System.out.print("\nInitial List: ");
        list.printList();

        list.addFirst(33);
        list.addFirst(21);
        list.addFirst(77);
        list.addLast(90);
        list.addLast(88);
        list.printList();
        list.removeFirst();
        list.removeLast();
        System.out.print("After removeFirst & removeLast: ");
        list.printList();
        System.out.println("Size: " + list.getSize());
        System.out.print("Enter element to search: ");
        int target = scanner.nextInt();
        int position = list.searchElement(target);

        if (position != -1)
            System.out.println("Element found at index: " + position);
        else
            System.out.println("Element not found");

        System.out.print("Enter limit to delete greater than: ");
        int threshold = scanner.nextInt();
        list.deleteGreaterThan(threshold);

        System.out.print("Final List: ");
        list.printList();

        System.out.println("Final Size: " + list.getSize());
    }
}
