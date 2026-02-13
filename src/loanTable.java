import java.util.Scanner;

public class loanTable 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("What is the amount of the loan?: ");
        double p = sc.nextDouble();

        System.out.print("How long is the loan in years?: ");
        int years = sc.nextInt();
        
        System.out.print("What is the low interest rate? (%): ");
        double lowRate = sc.nextDouble();

        System.out.print("What is the high interest rate? (%): ");
        double highRate = sc.nextDouble();

        System.out.println("\nAnnual Interest Rate    Monthly Payment");
        System.out.println("-----------------------------------------");


        for(double rate = lowRate; rate <= highRate + 0.0001; rate += 0.25)
        {
            double k = rate/100.0/12.0;
            double n = 12*years;
            double c = Math.pow((1+k),n);

            double a = (p*k*c)/(c-1);

            System.out.printf("%6.2f%%                 %.2f\n", rate, a);     //used to make the table
            
        }

        sc.close();
    }
}
