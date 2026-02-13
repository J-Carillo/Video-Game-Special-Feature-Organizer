import java.util.Scanner;

public class QuadraticJAC 
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the a value of the function: ");
        double a = sc.nextDouble();

        System.out.print("Enter the b value of the function: ");
        double b = sc.nextDouble();

        System.out.print("Enter the c value of the function: ");
        double c = sc.nextDouble();

        double disc = Math.sqrt(b*b-4*a*c);
        double root1 = (-b+disc)/(2*a);
        double root2 = (-b-disc)/(2*a);
    

        if(disc>0)
        {
            System.out.println("The roots of the function are " + root1 + " and " + root2);
        }
        else if(disc==0)
        {
            System.out.println("The root of the function is " + root1);
        }
        else
        {
            System.out.println("The roots of the function are " + (-b/(2*a)) + " + or - " + (Math.sqrt(-disc/(2*a))));
        }

        sc.close();
    }
}
