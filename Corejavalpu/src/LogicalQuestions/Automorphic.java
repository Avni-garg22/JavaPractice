package LogicalQuestions;
import java.util.*;

public class Automorphic {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int n = s.nextInt();

        int square = n * n;
        int temp = n;
        int pow = 1;

        // find 10^digits of n
        while (temp > 0) {
            temp /= 10;
            pow *= 10;
        }

        if (square % pow == n) {
            System.out.println("Automorphic number");
        } else {
            System.out.println("Not an Automorphic number");
        }
    }
}
