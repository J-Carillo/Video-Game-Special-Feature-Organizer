import java.util.Scanner;

public class Greetings5 
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        String input = "yes";                                //initialize loop control variable

        while(input.equalsIgnoreCase("yes"))  //test loop control variable
        {
            System.out.print("Enter your first number: ");
            int firstNum = sc.nextInt();
            System.out.print("Enter your last number: ");
            int lastNum = sc.nextInt();
            System.out.println(" " + firstNum + "+" + lastNum + "=" + (firstNum+lastNum) );
            System.out.println("Congratulations on your fourth program! ");
            System.out.print("Do you want to run again?: ");
            input = sc.nextLine();    //this input strips the return from the previous number
            input = sc.nextLine();    //modify loop control variable this input is the yes!
            
        }
        sc.close();
    }
}
