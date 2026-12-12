import java.util.Scanner;

/**
 * Draws a rectangle, triangle, hexagon, octagon or pentagon of asterisks
 * from a shape letter and side length entered by the user, with input validation.
 */
public class DrawingShapes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter a shape: r (rectangle), t (triangle), h (hexagon), o (octagon), p (pentagon)");
        String shapeStr = scanner.nextLine();
        
        if (shapeStr.length() == 0) {
            System.out.println("Invalid shape");
            System.out.println("Goodbye!");
            return;
        }
        
        char shape = shapeStr.charAt(0);
        
        if (shape != 'r' && shape != 't' && shape != 'h' && shape != 'o' && shape != 'p') {
            System.out.println("Invalid shape");
            System.out.println("Goodbye!");
            return;
        }
        
        System.out.println("Enter a length");
        int length = scanner.nextInt();
        
        if (length <= 1) {
            System.out.println("Length must be greater than 1");
            System.out.println("Goodbye!");
            return;
        }
        
        if (shape == 'r') {
            System.out.println("Enter a height");
            int height = scanner.nextInt();
            
            if (height <= 1) {
                System.out.println("Height must be greater than 1");
                System.out.println("Goodbye!");
                return;
            }
            
            System.out.println("Below is a " + length + " by " + height + " rectangle of *");
            
            // This section of source code draws a rectangle
            for (int i = 0; i < height; i++) {
                for (int j = 0; j < length; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        } 
        else if (shape == 't') {
            System.out.println("Below is a triangle with two side lengths of " + length + " *");
            
            // This section of source code draws a triangle
            for (int i = 1; i <= length; i++) {
                for (int j = 0; j < length - i; j++) {
                    System.out.print(" ");
                }
                for (int j = 0; j < 2 * i - 1; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        } 
        else if (shape == 'h') {
            System.out.println("Below is a hexagon with side lengths of " + length + " *");
            
            // This section of source code draws a hexagon
            for (int i = 1; i <= length; i++) {
                for (int j = 0; j < length - i; j++) {
                    System.out.print(" ");
                }
                for (int j = 0; j < length + 2 * (i - 1); j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            for (int i = length - 1; i >= 1; i--) {
                for (int j = 0; j < length - i; j++) {
                    System.out.print(" ");
                }
                for (int j = 0; j < length + 2 * (i - 1); j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        } 
        else if (shape == 'o') {
            System.out.println("Below is an octagon with side lengths of " + length + " *");
            
            // This section of source code draws an octagon
            for (int i = 1; i <= length - 1; i++) {
                for (int j = 0; j < length - i; j++) {
                    System.out.print(" ");
                }
                for (int j = 0; j < length + 2 * (i - 1); j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            for (int i = 0; i < length; i++) {
                for (int j = 0; j < length + 2 * (length - 1); j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            for (int i = length - 1; i >= 1; i--) {
                for (int j = 0; j < length - i; j++) {
                    System.out.print(" ");
                }
                for (int j = 0; j < length + 2 * (i - 1); j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        } 
        else if (shape == 'p') {
            System.out.println("Below is a pentagon with 4 side lengths of " + length + " *");
            
            // This section of source code draws a pentagon
            for (int i = 1; i <= length; i++) {
                for (int j = 0; j < length - i; j++) {
                    System.out.print(" ");
                }
                for (int j = 0; j < 2 * i - 1; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            for (int i = 0; i < length - 1; i++) {
                for (int j = 0; j < 2 * length - 1; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }
        
        scanner.close();
    }
}
