import java.util.Scanner;

public class grade {
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your grade: ");
        int grade = sc.nextInt();
        

        if(grade >= 90){
            System.out.println("Your number grade of " + grade + " is a letter of A");
        }
        else if(grade>=80){
            System.out.println("Your number grade of " + grade + " is a letter of B");
        }
        else if (grade>=70){
            System.out.println("Your number grade of " + grade + " is a letter of C");
        }
        else if (grade>=60){
            System.out.println("Your number grade of " + grade + " is a letter of D");
        }
        else{
             System.out.println("Your number grade of " + grade + " is a letter of F");

        }

        System.out.println(36%4);
        sc.close();
    }
}
