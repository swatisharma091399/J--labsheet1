import java.util.Scanner;

public class FloatToIntConversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept a floating-point number
        System.out.print("Enter a floating-point number: ");
        float num = sc.nextFloat();

        // Explicit type casting to int
        int converted = (int) num;

        // Displaying both values
        System.out.println("Original floating-point value: " + num);
        System.out.println("Converted integer value: " + converted);

        sc.close();
    }
}
