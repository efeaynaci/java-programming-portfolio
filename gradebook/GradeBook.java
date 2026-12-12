/**
 * Stores a set of numerical grades and computes summary statistics
 * (minimum, maximum, mean and mode).
 *
 * Demonstrates encapsulation with defensive copying, constructor and
 * method overloading, and widening conversions from int, long and float arrays.
 */
public final class GradeBook {
    // Instance variable to store the dataset
    private double[] grades;

    // Default constructor: constructs an empty double array of size 0
    public GradeBook() {
        this.grades = new double[0];
    }

    // Copy constructor: creates an independent copy of otherGradeBook's grades
    public GradeBook(GradeBook otherGradeBook) {
        if (otherGradeBook == null || otherGradeBook.grades == null) {
            this.grades = new double[0];
        } else {
            setGrades(otherGradeBook.grades);
        }
    }

    // Overloaded constructor for double array
    public GradeBook(double[] newGrades) {
        setGrades(newGrades);
    }

    // Overloaded constructor for float array (widening conversion)
    public GradeBook(float[] newGrades) {
        setGrades(newGrades);
    }

    // Overloaded constructor for int array (widening conversion)
    public GradeBook(int[] newGrades) {
        setGrades(newGrades);
    }

    // Overloaded constructor for long array (widening conversion)
    public GradeBook(long[] newGrades) {
        setGrades(newGrades);
    }

    // Mutator method to safely set grades from a double array (defensive copying)
    public void setGrades(double[] newGrades) {
        if (newGrades == null) {
            this.grades = new double[0];
            return;
        }
        this.grades = new double[newGrades.length];
        for (int i = 0; i < newGrades.length; i++) {
            this.grades[i] = newGrades[i];
        }
    }

    // Mutator method to safely set grades from a float array
    public void setGrades(float[] newGrades) {
        if (newGrades == null) {
            this.grades = new double[0];
            return;
        }
        this.grades = new double[newGrades.length];
        for (int i = 0; i < newGrades.length; i++) {
            this.grades[i] = newGrades[i]; 
        }
    }

    // Mutator method to safely set grades from an int array
    public void setGrades(int[] newGrades) {
        if (newGrades == null) {
            this.grades = new double[0];
            return;
        }
        this.grades = new double[newGrades.length];
        for (int i = 0; i < newGrades.length; i++) {
            this.grades[i] = newGrades[i]; 
        }
    }

    // Mutator method to safely set grades from a long array
    public void setGrades(long[] newGrades) {
        if (newGrades == null) {
            this.grades = new double[0];
            return;
        }
        this.grades = new double[newGrades.length];
        for (int i = 0; i < newGrades.length; i++) {
            this.grades[i] = newGrades[i]; 
        }
    }

    // Accessor method that returns a safe copy of the grades array
    public double[] getGrades() {
        double[] copy = new double[this.grades.length];
        for (int i = 0; i < this.grades.length; i++) {
            copy[i] = this.grades[i];
        }
        return copy;
    }

    // Helper method to check if the dataset is empty
    public boolean isEmpty() {
        return this.grades.length == 0;
    }

    // Returns a String representation of the grades dataset
    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        
        String result = "[";
        for (int i = 0; i < grades.length; i++) {
            result += grades[i];
            if (i < grades.length - 1) {
                result += ", ";
            }
        }
        result += "]";
        return result;
    }

    // Computes and returns the minimum grade in the array
    public double minGrade() {
        if (isEmpty()) return Double.NaN;
        
        double min = grades[0];
        for (int i = 1; i < grades.length; i++) {
            if (grades[i] < min) {
                min = grades[i];
            }
        }
        return min;
    }

    // Computes and returns the maximum grade in the array
    public double maxGrade() {
        if (isEmpty()) return Double.NaN;
        
        double max = grades[0];
        for (int i = 1; i < grades.length; i++) {
            if (grades[i] > max) {
                max = grades[i];
            }
        }
        return max;
    }

    // Computes and returns the arithmetic average of the grades
    public double averageGrade() {
        if (isEmpty()) return Double.NaN;
        
        double sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }
        return sum / grades.length;
    }

    // Computes and returns the mode (most frequent value) in the array
    // Returns NaN if the array is empty or if there is no unique mode
    public double modeGrade() {
        if (isEmpty()) return Double.NaN;

        int maxCount = 0;
        double mode = Double.NaN;
        boolean isUnique = true;

        for (int i = 0; i < grades.length; i++) {
            int count = 0;
            
            for (int j = 0; j < grades.length; j++) {
                if (grades[j] == grades[i]) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                mode = grades[i];
                isUnique = true;
            } else if (count == maxCount && grades[i] != mode) {
                isUnique = false;
            }
        }

        if (isUnique) {
            return mode;
        } else {
            return Double.NaN;
        }
    }
}