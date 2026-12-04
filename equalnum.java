import java.util.Scanner;
public class equalnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first Number:");
        int a = sc.nextInt();
        System.out.println("Enter second Number:");
        int b = sc.nextInt();
        System.out.println((a == b)? "True" : "False");
    }
}