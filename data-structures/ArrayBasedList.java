/**
 * A dynamic-array implementation of {@link ListADT}.
 * The backing array doubles in size when full, so appends run in amortized O(1).
 */
public class ArrayBasedList implements ListADT {

    private String[] list;
    // The number of elements currently on the list
    private int size;
    // Initial capacity of the array
    private static final int INITIAL_CAPACITY = 10;

    public ArrayBasedList() {
        list = new String[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public boolean add(int index, String s) {

        if (index < 0 || index > size) {
            return false;
        }
        if (size == list.length) {
            resize(list.length * 2);
        }
        for (int i = size; i > index; i--) {
            list[i] = list[i - 1];
        }
        list[index] = s;
        size++;
        return true;
    }

    @Override
    public String remove(int index) {
        if (index < 0 || index >= size) {
            return "";
        }
        String removed = list[index];
        for (int i = index; i < size - 1; i++) {
            list[i] = list[i + 1];
        }
        size--;
        list[size] = null;
        return removed;
    }

    @Override
    public void clear() {
        list = new String[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public String print(String sep) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < size; i++) {
            result.append(list[i]);
            if (i < size - 1) {
                result.append(sep);
            }
        }
        return result.toString();
    }

    @Override
    public String getIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds.");
        }
        return list[index];
    }

    // Helper method that resizes the array to a new capacity
    private void resize(int newCapacity) {
        String[] newList = new String[newCapacity];
        for (int i = 0; i < size; i++) {
            newList[i] = list[i];
        }
        list = newList;
    }

}
