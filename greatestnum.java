import java.util.Scanner;
public class greatesnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first Number:");
        int a = sc.nextInt();
        System.out.println("Enter second Number:");
        int b = sc.nextInt();
        System.out.println("Enter third Number:");
        int c = sc.nextInt();
        int greatest = ( a > b && a > c) ? a : (b > c) ? b :  c;
        System.out.println("Greatest number among " + a + ", " + b + ", and " + c + " is: " + greatest);
    }
}