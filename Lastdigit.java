import java.util.Scanner;
public class Lastdigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = sc.nextInt();
        int lastDigit = num % 10;
        System.out.println("Last digit of " + num + " is: " + lastDigit);
    }
}