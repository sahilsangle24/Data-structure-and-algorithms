
import java.util.Scanner;

public class Even_odd_ {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int num = sc.nextInt();

        if (num % 2 == 0) {
            System.out.println("This " + num + " is even");
        } else {
            System.out.println("This " + num + " is odd");
        }

        sc.close();
    }
}
