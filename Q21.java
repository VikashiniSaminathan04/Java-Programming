import java.util.Scanner;
public class Q21{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter your Roll No:");
    int r = sc.nextInt();
    System.out.println("Enter your Name:");
    String str = sc.next(); 
    System.out.printf("Roll No:");
    System.out.println(r);
    System.out.printf(",");
    System.out.printf("Name:");
    System.out.println(str);
    }
}