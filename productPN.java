import java.util.Scanner;
public class productPN{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first num:");
        int num1 = sc.nextInt();
        System.out.println("Enter the second num:");
        int num2 = sc.nextInt();
        int product = num1 * num2;
        if (product > 0){
            System.out.println("The product of " + num1 + " and " + num2 + " is " + product + " which is a Positive Number");
        }
        else if (product < 0){
            System.out.println("The product of " + num1 + " and " + num2 + " is " + product + " which is a Negative Number");
        }
        else{
            System.out.println("The product of " + num1 + " and " + num2 + " is 0");
        }
    }
}