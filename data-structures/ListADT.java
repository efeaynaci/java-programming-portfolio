/**
 * A minimal list abstract data type for String elements.
 * Implemented by {@link ArrayBasedList} and {@link LinkedBasedList}.
 */
public interface ListADT {

    /** Inserts {@code s} at {@code index}; returns false if the index is invalid. */
    boolean add(int index, String s);

    /** Removes and returns the element at {@code index}; returns "" if the index is invalid. */
    String remove(int index);

    /** Removes every element. */
    void clear();

    /** Returns all elements joined by {@code sep}. */
    String print(String sep);

    /** Returns the element at {@code index}. */
    String getIndex(int index);
}
