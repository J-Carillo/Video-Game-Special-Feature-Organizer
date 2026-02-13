import java.util.Scanner;

public class nameAndAge 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many names? ");
        int num = sc.nextInt();
        sc.nextLine();

        String [] names = new String[num];
        int [] ages = new int[num];


        for(int i = 0; i < num; i++)
        {
            System.out.print("Enter name " + (i+1) + ": ");
            names[i] = sc.nextLine();

            System.out.print("Enter age for " + names[i] + ": ");
            ages[i] = sc.nextInt(); 
            sc.nextLine();

        }

        System.out.print("Name\tAge");
        for(int i = 0; i < num; i++)
        {
            System.out.println();
            System.out.print(names[i] + "\t" + ages[i]);
        }

        sc.close();
    }
}
