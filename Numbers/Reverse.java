import java.util.Scanner;
// Reverse the given number using a while loop.
public class Reverse{
    public static void main(String[] args) {
        
       Scanner sc = new Scanner(System.in);
       
    int reverse = 0;
    int temp=123;

    while (temp != 0) {
        int digit = temp % 10;
        reverse = reverse * 10 + digit;
        temp = temp / 10;
    }

    System.out.println(reverse);
}
          
        }
       

    
