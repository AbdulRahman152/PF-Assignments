import java.util.Scanner;

public class DecimaltoBinary {
    public static void main(String[] args) {
        Scanner db = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int number = db.nextInt();

        String binary = Integer.toBinaryString(number);
        System.out.println("Binary: " + binary);
    }
}
