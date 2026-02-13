import java.util.Scanner;

public class checkMailJAC 
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("First dimension of the box: ");
        double dim1 = sc.nextDouble();

        System.out.print("Second dimension of the box: ");
        double dim2 = sc.nextDouble();

        System.out.print("Third dimension of the box: ");
        double dim3 = sc.nextDouble();

        System.out.print("Enter the weight of the box: ");
        double weight = sc.nextDouble();

        if((dim1>dim2)&&(dim1>dim3))
        {
            double length = dim1;
            double width = dim2;
            double height = dim3;
            double girth = (2*height)+(2*width);

            if((weight > 70) && (length+girth>100))
            {
                System.out.println("Package is too large and too heavy. ");
            }
            else if(length+girth>100)
            {
                System.out.println("Package is too large. ");
            }
            else if(weight>70)
            {
                System.out.println("Package is too heavy. ");
            }
            else
            {
                System.out.println("Package is acceptable. ");
            }

        }


        else if((dim2>dim1) && (dim2>dim3))
        {
            double length = dim2;
            double width = dim1;
            double height = dim3;
            double girth = (2*height)+(2*width);

            if((weight > 70) && (length+girth>100))
            {
                System.out.println("Package is too large and too heavy. ");
            }
            else if(length+girth>100)
            {
                System.out.println("Package is too large. ");
            }
            else if(weight>70)
            {
                System.out.println("Package is too heavy. ");
            }
            else
            {
                System.out.println("Package is acceptable. ");
            }
        }


        else if((dim3>dim1) && (dim3>dim2))
        {
            double length = dim3;
            double width = dim1;
            double height = dim2;
            double girth = (2*height)+(2*width);

            if((weight > 70) && (length+girth>100))
            {
                System.out.println("Package is too large and too heavy. ");
            }
            else if(length+girth>100)
            {
                System.out.println("Package is too large. ");
            }
            else if(weight>70)
            {
                System.out.println("Package is too heavy. ");
            }
            else
            {
                System.out.println("Package is acceptable. ");
            }
        }
        else
        {   
            double length = dim1;
            double width = dim2;
            double height = dim3;
            double girth = (2*height)+(2*width);
            
            if((weight > 70) && (length+girth>100))
            {
                System.out.println("Package is too large and too heavy. ");
            }
            else if(length+girth>100)
            {
                System.out.println("Package is too large. ");
            }
            else if(weight>70)
            {
                System.out.println("Package is too heavy. ");
            }
            else
            {
                System.out.println("Package is acceptable. ");
            }
        }

        sc.close();
    }
}
