import java.util.Scanner;
public class divisibleby3and5{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num = sc.nextInt();
        if ( (num % 10) % 3 == 0 && (num % 10) % 5 == 0){
            System.out.println(num + " is divisible by both 3 and 5");
        }
        else{
            System.out.println(num + " is not divisible by both 3 and 5");
        }
    }
}