import java.util.Scanner;

public class wpp5 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        // Taking inputs
        System.out.print("Enter base in cm: ");
        double base = sc.nextDouble();
        
        System.out.print("Enter height in cm: ");
        double height = sc.nextDouble();
        
        // Area in square centimeters
        double areaSqCm = 0.5 * base * height;
        
        // Convert cm to inches (1 inch = 2.54 cm)
        double baseInches = base / 2.54;
        double heightInches = height / 2.54;
        
        // Area in square inches
        double areaSqIn = 0.5 * baseInches * heightInches;
        
        // Output
        System.out.println("The Area of the triangle in sq in is " 
                + areaSqIn + " and sq cm is " + areaSqCm);
        
        sc.close();
    }
}