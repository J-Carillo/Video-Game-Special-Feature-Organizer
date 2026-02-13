import java.util.Scanner;

public class IRS_JAC 
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);

        while(true)
      {
         System.out.print("Filing Status (1 for single, 2 for married): ");
         double status = sc.nextDouble();

         System.out.print("Enter your taxable income: ");
         double income = sc.nextDouble();

            if(status == 1)
        {
             if(income <= 27050)
             {
                System.out.println("Your Federal Tax = $" + (0.15*income));
             }
             else if(income > 27050 && income <= 65550)
             {
                System.out.println("Your Federal Tax = $" + (4057.50 + 0.275*(income-27050)));
             }
             else if(income > 65550 && income <= 136750)
             {
                System.out.println("Your Federal Tax = $" + (14645 + 0.305*(income-65550)));
             }
             else if(income > 136750 && income <= 297350)
             {
                System.out.println("Your Federal Tax = $" + (36361 + 0.355*(income-136750)));
             }
             else
             {
                System.out.println("Your Federal Tax = $" + (93374 + 0.391*(income-297350)));
             }
        }


        if(status == 2)
        {
            if(income <= 45200)
             {
                System.out.println("Your Federal Tax = $" + (0.15*income));
             }
             else if(income > 45200 && income <= 109250)
             {
                System.out.println("Your Federal Tax = $" + (6780 + 0.275*(income-45200)));
             }
             else if(income > 109250 && income <= 166500)
             {
                System.out.println("Your Federal Tax = $" + (24393.75 + 0.305*(income-109250)));
             }
             else if(income > 166500 && income <= 297350)
             {
                System.out.println("Your Federal Tax = $" + (41855 + 0.355*(income-166500)));
             }
             else
             {
                System.out.println("Your Federal Tax = $" + (88306.75 + 0.391*(income-297350)));
             }
        }

        System.out.println("Do you want to play again? (1 for yes, 2 for no): ");
        int input = sc.nextInt();

        if(input == 2)
         {
            break;
         }

      }
   
        sc.close();
    }
}
