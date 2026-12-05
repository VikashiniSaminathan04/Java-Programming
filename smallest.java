import java.util.Scanner;
public class smallest{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first num:");
        int num1 = sc.nextInt();
        System.out.println("Enter the second num:");
        int num2 = sc.nextInt();
        if(num1 == num2){
            System.out.println(num1 + " and " + num2 + " are equal");
        }
        else if(num1 < num2){
            System.out.println(num1 + " is the smallest number" );            
        }
        else{
            System.out.println(num2 + " is the smallest number");
        }
    }
}