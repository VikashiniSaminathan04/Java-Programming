import java.util.Scanner;
public class middledigit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 3-digit Number:");
        int num = sc.nextInt();
        int middleDigit = (num / 10) % 10;
        System.out.println("Middle digit of " + num + " is: " + middleDigit);
    }
}