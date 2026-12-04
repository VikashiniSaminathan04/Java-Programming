import java.util.Scanner;
public class Sumofdigits {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 3-digit Number:");
        int num = sc.nextInt();
        int firstDigit = num / 100;
        int lastDigit = num % 10;
        System.out.println("Sum of first and last digit of " + num + " is : " + (firstDigit + lastDigit));
    }
}