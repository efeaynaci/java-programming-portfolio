/** Exercises GradeBook with empty, double[] and int[] datasets. */
public class GradeBookDemo {
    public static void main(String[] args) {
        // Test 1: Default constructor
        System.out.println("--- Test 1 ---");
        GradeBook gb1 = new GradeBook();
        System.out.println("gb1 data = " + gb1.toString());
        System.out.println("Min = " + gb1.minGrade());
        System.out.println("Max = " + gb1.maxGrade());
        System.out.println("Average = " + gb1.averageGrade());
        System.out.println("Mode = " + gb1.modeGrade());
        System.out.println("Is Empty? " + gb1.isEmpty());
        
        // Test 2: Constructor with double[]
        System.out.println("\n--- Test 2 ---");
        double[] gradesDouble = { 90.0, 80.0, 95.0, 90.0 };
        GradeBook gb2 = new GradeBook(gradesDouble);
        System.out.println("gb2 data = " + gb2.toString());
        System.out.println("Min = " + gb2.minGrade());
        System.out.println("Max = " + gb2.maxGrade());
        System.out.println("Average = " + gb2.averageGrade());
        System.out.println("Mode = " + gb2.modeGrade());
        System.out.println("Is Empty? " + gb2.isEmpty());

        // Test 3: Constructor with int[]
        System.out.println("\n--- Test 3 ---");
        int[] gradesInt = { 70, 85, 90, 75 };
        GradeBook gb3 = new GradeBook(gradesInt);
        System.out.println("gb3 data = " + gb3.toString());
        System.out.println("Average = " + gb3.averageGrade());
        System.out.println("Mode = " + gb3.modeGrade());
    }
}