import java.util.Scanner;

public class GradeAverageJC
{
    public static void main(String[]args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many courses do you have? ");
        int numberofGrades = sc.nextInt();
        sc.nextLine();

        System.out.println();
        
        int grade[] = new int[numberofGrades];
        String course[] = new String[numberofGrades];
        char letter [] = new char[numberofGrades];
        double qualityPoint[] = new double[numberofGrades];

        String classType[] = new String[numberofGrades];        //Regular, Honors, or AP classes
        int weightedGrade[] = new int [numberofGrades];         //final numeric grade + class bonus (Honors classes get +6 to final grade, AP classes +7)
        double weightedGPA[] = new double[numberofGrades];      //Weighted GPA on a 5.0 scale
        

        double sum = 0;
        double sumGPA = 0;
        double sumWeightedGrade = 0;
        double sumWeightedGPA = 0;
        
        
        
        for (int n = 0; n < numberofGrades; n++) 
        {
            System.out.print("What is the course name for class " + (n + 1) + "? ");
            course[n] = sc.nextLine();
            
        }

        System.out.println();
        
        for (int n = 0; n < numberofGrades; n++) 
        {
            System.out.print("Enter grade for " + course[n] + ": ");
            grade[n] = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter class type (Regular, Honors, AP) for " + course[n] + ": ");
            classType[n] = sc.nextLine();

            //calculation for weighted numeric grade
            if(classType[n].equalsIgnoreCase("Honors"))
            {
                weightedGrade[n] = grade[n] + 6;
            }
            else if(classType[n].equalsIgnoreCase("AP"))
            {
                weightedGrade[n] = grade[n] + 7;
            }
            else
            {
                weightedGrade[n] = grade[n];  //no bonus for regular classes
            }

            sum += grade[n];
            sumWeightedGrade += weightedGrade[n];
            
            //unweighted numeric grade and unweighted GPA calculation
            if(grade[n] >= 90 && grade[n] <= 100)
            {
                letter[n] ='A';
                qualityPoint[n] = 4.0;
                
            }
            else if(grade[n]>= 80)
            {
                letter[n] = 'B';
                qualityPoint[n] = 3.0;
                
            }
            else if(grade[n] >= 70)
            {
                letter[n] = 'C';
                qualityPoint[n] = 2.0;
                
            }
            else if(grade[n] >= 60)
            {
                letter[n] = 'D';
                qualityPoint[n] = 1.0;
                
            }
            else
            {
                letter[n] = 'F';
                qualityPoint[n] = 0.0;
                
            }

            sumGPA += qualityPoint[n];


            //weighted GPA (5.0 scale) ---> +0.5 GPA points for Honors, +1.0 GPA points for AP
            if(classType[n].equalsIgnoreCase("Honors"))
            {
                weightedGPA[n] = qualityPoint[n] + 0.5;
            }
            else if(classType[n].equalsIgnoreCase("AP"))
            {
                weightedGPA[n] = qualityPoint[n] + 1.0;
            }
            else
            {
                weightedGPA[n] = qualityPoint[n]; //Regular
            }

            sumWeightedGPA += weightedGPA[n];
        }

        System.out.println();
        System.out.println("Course\t\tGrade\t\tLetter Grade\t\tClass Type\t\tWeighted Grade");
        System.out.println("------------------------------------------------------------------------------------------------------");

        for(int n = 0; n < numberofGrades; n++)
        {
            System.out.println(course[n] + "\t\t" + grade[n] + "\t\t" + letter[n] + "\t\t" + classType[n] + "\t\t" + weightedGrade[n]);
        }
        
        double average = sum/numberofGrades;
        average = Math.round(average * 100.0)/100.0;

        double weightedAverage = sumWeightedGrade / numberofGrades;
        weightedAverage = Math.round(weightedAverage * 100.0)/100.0;

        double GPA = sumGPA / numberofGrades;
        GPA = Math.round(GPA * 100.0)/100.0;

        double weightedGPAAvg = sumWeightedGPA / numberofGrades;
        weightedGPAAvg = Math.round(weightedGPAAvg * 100.0)/100.0;

        System.out.println();
        System.out.println("Grade Average: " + average);
        System.out.println("Unweighted GPA: " + GPA);
        System.out.println("Weighted Grade Average: " + weightedAverage);
        System.out.println("Weighted GPA (5.0 scale): " + weightedGPAAvg);
        
        sc.close();
    }
}

    
      
        
 
