import java.util.Scanner;

public class Greetings3
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
          
        System.out.print("Enter your first number: ");
        int firstNum = sc.nextInt();

        System.out.print("Enter your last number: ");
        int lastNum = sc.nextInt();
        int sum = firstNum + lastNum;
        System.out.println(" " + firstNum + "+" + lastNum + "=" + sum);
        sc.close();
    }
        
}
    

   
    

