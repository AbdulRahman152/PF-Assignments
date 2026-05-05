import java.io.File;
import java.util.HashMap;
import java.util.Scanner;
class HashMapSalesTotal {
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        File file = new File("products.txt");
        Scanner sc;
        try {
            sc = new Scanner(file);
            if (sc.hasNextLine()) {
                sc.nextLine();
            }
        while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split("\\s+");
                int amount = Integer.parseInt(parts[parts.length - 1]);
                String productName = parts[parts.length - 3] + " " + parts[parts.length - 2];
                boolean result = hm.containsKey(productName);
                if (result) {
                    int oldAmount = hm.get(productName);
                    oldAmount = oldAmount + amount;
                    hm.put(productName, oldAmount);
                } else {
                    hm.put(productName, amount);
                }
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error occurred :" + e);
        }
        for (String key : hm.keySet()) {
            System.out.println(key + " = " + hm.get(key));
        }
    }
}