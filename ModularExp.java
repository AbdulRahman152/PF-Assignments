public class ModularExp {
    public static void main(String[] args) {

        int x = 1500;
        int e = 17;
        int n = 2773;

        int result = modExp(x, e, n);
        System.out.println("Result: " + result);
    }

    public static int modExp(int x, int e, int n) {

        String binary = Integer.toBinaryString(e);
        int t = binary.length();

        int y = 1;

        for (int i = 0; i < t; i++) {

            y = (y * y) % n;

            if (binary.charAt(i) == '1') {
                y = (y * x) % n;
            }
            System.out.println("Bit: " + binary.charAt(i) + " | y: " + y);

        }

        return y;
    }
}