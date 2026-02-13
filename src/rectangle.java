import java.util.Scanner;

public class rectangle
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
          
        System.out.print("Enter the length of the rectangle: ");
        double length = sc.nextDouble();

        System.out.print("Enter the width of the rectangle: ");
        double width = sc.nextDouble();
        double area = length * width;
        double perimeter = (2*length)+(2*width);

        System.out.println("A rectangle with a length of " + length + " and a width of " + width);
        System.out.print("has an area of " + area + " and a perimeter of " + perimeter);
        sc.close();
    }
        
}