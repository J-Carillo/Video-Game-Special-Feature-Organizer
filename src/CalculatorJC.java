import java.util.Scanner;

public class CalculatorJC
{
    public static void main(String[] args) 
{
    Scanner sc = new Scanner(System.in);

    System.out.print("How many numbers? ");
    int count = sc.nextInt();

    double[] numbers = new double[count];
    String[] operators = new String[count - 1];

    
    for (int i = 0; i < count; i++) {
        System.out.print("Enter number " + (i + 1) + ": ");
        numbers[i] = sc.nextDouble();
        if (i < count - 1) 
        {
            System.out.print("Enter operator (+, -, *, /): ");
            operators[i] = sc.next();
        }
    }

    
    for (int i = 0; i < operators.length; i++) {
        if (operators[i].equals("*") || operators[i].equals("/"))
        {
            if (operators[i].equals("*"))
                numbers[i + 1] = multiply(numbers[i], numbers[i + 1]);

            else
                numbers[i + 1] = divide(numbers[i], numbers[i + 1]);
            numbers[i] = 0;
            operators[i] = "+";
        }
    }

    
    double answer = numbers[0];
    for (int i = 0; i < operators.length; i++) 
    {
        if (operators[i].equals("+"))
            answer = add(answer, numbers[i + 1]);

        else if (operators[i].equals("-"))
            answer = subtract(answer, numbers[i + 1]);
    }

    System.out.println("Answer: " + answer);
    sc.close();
}

    public static double add(double a, double b)
    {
        return(a+b);
    }

    public static double subtract(double a, double b)
    {
        return(a-b);
    }

    public static double divide(double a, double b)
    {
        return(a/b);
    }

    public static double multiply(double a, double b)
    {
        return(a*b);
    }
    
}