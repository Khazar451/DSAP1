/**
 * Used for: Member's list of borrowed books
 */
public class ProjectLinkedList<T> {
    // Node class to store data and pointer
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node<T> head;

    // ⚡ Bolt: Added a tail pointer to track the end of the list.
    // This allows appending elements in O(1) time instead of O(n),
    // vastly improving performance for operations like enqueue.
    private Node<T> tail;
    private int size;

    public ProjectLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    // Adding to the list
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            // ⚡ Bolt: Initialize tail on the first element
            tail = newNode;
        } else {
            // ⚡ Bolt: Append in O(1) time using the tail pointer
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // Adding to the front (for Stack/Push)
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
        // ⚡ Bolt: Update tail if the list was empty
        if (tail == null) {
            tail = head;
        }
        size++;
    }

    // Removing from the front (for Stack/Pop and Queue/Dequeue)
    public T removeFirst() {
        if (head == null) return null;
        T data = head.data;
        head = head.next;
        // ⚡ Bolt: Clear tail if the list becomes empty
        if (head == null) {
            tail = null;
        }
        size--;
        return data;
    }

    // Removing specific object (for Returning books)
    public boolean remove(T data) {
        if (head == null) return false;

        if (head.data.equals(data)) {
            head = head.next;
            // ⚡ Bolt: Clear tail if the list becomes empty
            if (head == null) {
                tail = null;
            }
            size--;
            return true;
        }

        Node<T> current = head;
        while (current.next != null && !current.next.data.equals(data)) {
            current = current.next;
        }

        if (current.next != null) {
            // ⚡ Bolt: Update tail if we are removing the last element
            if (current.next == tail) {
                tail = current;
            }
            current.next = current.next.next;
            size--;
            return true;
        }
        return false;
    }

    // Peek at the first element for waitlist
    public T getFirst() {
        if (head == null) return null;
        return head.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
