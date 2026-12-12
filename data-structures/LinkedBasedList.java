/**
 * A singly linked list implementation of {@link ListADT}.
 * Insertion and removal at the head run in O(1); indexed access is O(n).
 */
public class LinkedBasedList implements ListADT {
    private Node head;
    private int size;

    // Constructor
    public LinkedBasedList() {
        head = null;
        size = 0;
    }

    // Adds an element at a specific index
    @Override
    public boolean add(int index, String s) {

        if (index < 0 || index > size) {
            return false;
        }
        Node newNode = new Node(s);
        if (index == 0) {
            newNode.setNext(head);
            head = newNode;
        } else {
            Node previous = getNode(index - 1);
            newNode.setNext(previous.getNext());
            previous.setNext(newNode);
        }
        size++;
        return true;
    }

    // Removes an element at a specific index
    @Override
    public String remove(int index) {
        if (index < 0 || index >= size) {
            return "";
        }
        Node removed;
        if (index == 0) {
            removed = head;
            head = head.getNext();
        } else {
            Node previous = getNode(index - 1);
            removed = previous.getNext();
            previous.setNext(removed.getNext());
        }
        size--;
        return removed.getValue();
    }

    // Clears the entire list and resets the size
    @Override
    public void clear() {
        head = null;
        size = 0;
    }

    @Override
    public String print(String sep) {
        if (head == null) {
            return ""; // Return an empty string if the list is empty
        }

        StringBuilder result = new StringBuilder(head.getValue());
        Node current = head.getNext();

        while (current != null) {
            result.append(sep).append(current.getValue());
            current = current.getNext();
        }
        return result.toString();
    }

    @Override
    public String getIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds.");
        }

        return getNode(index).getValue();
    }

    // Helper method that returns the node at the specified index
    private Node getNode(int index) {
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.getNext();
        }
        return current;
    }
}
