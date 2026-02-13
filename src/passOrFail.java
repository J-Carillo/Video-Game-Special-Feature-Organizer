import java.util.Scanner;

public class passOrFail 
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many grades? ");
        int num = sc.nextInt();
        
        int [] grades = new int[num];
        int [] passing = new int[num];
        int [] failing = new int [num];
        String [] courses = new String[num];

        int passCount = 0;
        int failCount = 0;

        for(int i = 0; i < num; i++) 
        {
            System.out.print("Enter grade for class " + (i+1) + ": ");
            grades[i] = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter course name for class " + (i+1) + ": ");
            courses[i] = sc.nextLine();
        }

        sc.nextLine();

        for(int i = 0; i < num; i++)
        {
            if(grades[i] >= 70)
            {
                passing[passCount] = grades[i];
                passCount++;
            }
            else if(grades[i] < 70)
            {
                failing[failCount] = grades[i];
                failCount++;
            }
        }

        System.out.print("List of Grades: ");
        for(int i = 0; i < num; i++)
        {
            System.out.print(grades[i] + " ");
        }

        System.out.println();

        System.out.print("Failing grades: ");
        for(int i = 0; i < failCount; i++)
        {
            System.out.print(failing[i] + " ");
        }

        System.out.println();

        System.out.print("Passing grades: ");
        for(int i = 0; i < passCount; i++)
        {
            System.out.print(passing[i] + " ");
        }

        System.out.println();

        for(int i = 0; i < num; i++)
        {
            System.out.println(courses[i] + " Grade : " + grades[i]);
        }

        sc.close();
    }
}
