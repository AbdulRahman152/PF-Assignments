import java.util.Scanner;

public class DecimaltoBinaryArray { 
    public static int[] convertToBinary(int number) {
        
        int temp = number;
        int count = 0;

        while (temp > 0) {
            temp = temp / 2;
            count++;
        }

       
        int[] binary = new int[count];

        int index = count - 1;
        while (number > 0) {
            binary[index] = number % 2;
            number = number / 2;
            index--;
        }

        return binary; 
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        int[] result = convertToBinary(number);

        
        System.out.print("Binary Array = [");
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
            if (i < result.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
        input.close();
    }
    
}