import java.util.Scanner;
public class Swapm2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First Number:");
        int a = sc.nextInt();
        System.out.println("Enter Second Number:");
        int b = sc.nextInt();
        System.out.println("Before Swapping : a = " + a + ", b = " + b);
        a = a * b;
        b = a / b;
        a = a / b;
        System.out.println("After Swapping : a = " + a + " , b = " + b);
    }
}