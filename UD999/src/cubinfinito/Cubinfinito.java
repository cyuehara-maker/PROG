package cubinfinito;

import java.util.ArrayList;
import java.util.Collections;

public class Cubinfinito {
    public static void main(String[] args) {

        esCubinfinito(1);
        esCubinfinito(10);
        esCubinfinito(1234);
        esCubinfinito(513);
    }

    private static void esCubinfinito(int x) {

        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        
        while (true) {
            
            System.out.print(" " + x + " -");
            arr.add(digits(x));
            x = cubifinit(x);

            if (x == 1) {
                System.out.println("> cubifinito");
                break;
            }

            if (arr.contains(digits(x))) {
                System.out.println("> no cubifinito");
                break;
            }

            arr.add(digits(x));
        }
    }

    private static int cubifinit(int x) {

        int sum = 0;

        while (x > 0) {
            int digit = x % 10;
            sum += Math.powExact(digit, 3);
            x /= 10;
        }

        return sum;
    }

    private static ArrayList<Integer> digits(int x) {

        ArrayList<Integer> arr = new ArrayList<>();

        while (x > 0) {
            arr.add(x % 10);
            x /= 10;
        }
        Collections.sort(arr);

        return arr;
    }
}
