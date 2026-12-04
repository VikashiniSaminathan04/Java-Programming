import java.util.Scanner;
public class absolutenum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number:");
        int num = sc.nextInt();
        int absoluteValue = Math.abs(num);
        System.out.println("Absolute value of " + num + " is: " + absoluteValue);
    }
}