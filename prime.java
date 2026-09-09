
import java.util.Scanner;

public class grade {
    public static void main(String[] args) {

  Scanner sc = new Scanner(System.in);
 System.out.print("Enter a number: ");
   int n = sc.nextInt();
boolean p = true;
if (n <= 1) {
            p = false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    p = false;
                    break;
                }
            }
        }
if (p) {     System.out.println("Prime Number");
        } else {
            System.out.println("Not a prime");
        }
    }
}

