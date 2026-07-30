import java.util.Scanner;

public class nameOrdering 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name with this format (last name, first name): ");
        String name = sc.nextLine();

        int pos = name.indexOf(',');
        System.out.print(name.substring(pos+2,name.length()) + ", " + name.substring(0,pos));

        
        
    }    
}
