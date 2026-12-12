/** Runs the same operations on both list implementations to show they behave identically. */
public class ListDemo {

    private static void exercise(String label, ListADT list) {
        System.out.println("--- " + label + " ---");
        list.add(0, "Istanbul");
        list.add(1, "Ankara");
        list.add(2, "Izmir");
        list.add(1, "Bursa");
        System.out.println("After adds:      " + list.print(", "));
        System.out.println("Element at 2:    " + list.getIndex(2));
        System.out.println("Removed index 0: " + list.remove(0));
        System.out.println("After remove:    " + list.print(", "));
        System.out.println("Invalid add:     " + list.add(10, "Antalya"));
        list.clear();
        System.out.println("After clear:     \"" + list.print(", ") + "\"");
        System.out.println();
    }

    public static void main(String[] args) {
        exercise("ArrayBasedList", new ArrayBasedList());
        exercise("LinkedBasedList", new LinkedBasedList());
    }
}
