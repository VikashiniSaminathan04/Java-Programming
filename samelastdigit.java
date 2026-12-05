import java.util.Scanner;
public class samelastdigit{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number:");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number:");
        int num2 = sc.nextInt();
        if (num1 % 10 == num2 % 10){
            System.out.println(num1 + " and " + num2 + " have the same last digit");
        }
        else{
            System.out.println(num1 + " and " + num2 + " do not have the same last digit");
        }
    }
}