import java.util.Scanner;

public class AsciiValue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);  // Read first character

        int ascii = (int) ch;  // Convert char to int (ASCII value)
        System.out.println("ASCII value of '" + ch + "' is: " + ascii);
    }
}

