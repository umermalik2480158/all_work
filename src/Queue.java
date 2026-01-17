class QueueBase {
    void enqueue(int value) {}
    int dequeue() { return -1; }
    int peek() { return -1; }
    boolean isEmpty() { return true; }
    void printQueue() {}
}

class QueueArray extends QueueBase {

    private int[] elements;
    private int count;
    private int backIndex;

    public QueueArray(int capacity) {
        elements = new int[capacity];
        count = 0;
        backIndex = -1;
    }

    public void enqueue(int value) {
        if (count == elements.length) {
            resize();
        }
        elements[++backIndex] = value;
        count++;
    }

    public int dequeue() {
        if (isEmpty())
            return -1;

        int deletedValue = elements[0];

        for (int i = 0; i < backIndex; i++) {
            elements[i] = elements[i + 1];
        }

        backIndex--;
        count--;
        return deletedValue;
    }

    public int peek() {
        if (isEmpty())
            return -1;
        return elements[0];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    private void resize() {
        int[] newElements = new int[elements.length * 2];
        for (int i = 0; i < count; i++)
            newElements[i] = elements[i];
        elements = newElements;
    }

    public void printQueue() {
        for (int i = 0; i <= backIndex; i++)
            System.out.print(elements[i] + " ");
        System.out.println();
    }
}

class QueueLinkedList extends QueueBase {

    private Node frontNode;
    private Node rearNode;

    private class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }
    }

    public void enqueue(int value) {
        Node newNode = new Node(value);

        if (rearNode == null) {
            frontNode = rearNode = newNode;
            return;
        }

        rearNode.next = newNode;
        rearNode = newNode;
    }

    public int dequeue() {
        if (isEmpty())
            return -1;

        int deletedValue = frontNode.value;
        frontNode = frontNode.next;

        if (frontNode == null)
            rearNode = null;

        return deletedValue;
    }

    public int peek() {
        if (isEmpty())
            return -1;
        return frontNode.value;
    }

    public boolean isEmpty() {
        return frontNode == null;
    }

    public void printQueue() {
        Node current = frontNode;
        while (current != null) {
            System.out.print(current.value + " ");
            current = current.next;
        }
        System.out.println();
    }
}

public class Queue {
    public static void main(String[] args) {

        QueueBase q1 = new QueueArray(3);
        q1.enqueue(10);
        q1.enqueue(20);
        q1.enqueue(30);
        q1.dequeue();
        q1.enqueue(40);
        q1.printQueue();

        QueueBase q2 = new QueueLinkedList();
        q2.enqueue(5);
        q2.enqueue(15);
        q2.enqueue(25);
        q2.dequeue();
        q2.printQueue();
    }
}
