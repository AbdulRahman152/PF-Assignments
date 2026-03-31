import java.util.Scanner;

public class DecimaltoBinaryString {
    public static String BinarytoString(int number) {
        if (number == 0) {
            return "A"; 
        }

        String result = "";

        while (number > 0) {
            int remainder = number % 2;

            if (remainder == 0) {
                result = "A" + result; // 0 -> A
            } else {
                result = "B" + result; // 1 -> B
            }

            number = number / 2;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner dbs = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = dbs.nextInt();

        String output = BinarytoString(num);

        System.out.println("Binary digit as String = " + output);
    }
    
}