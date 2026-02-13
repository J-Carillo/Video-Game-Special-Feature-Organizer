import java.util.Scanner;

public class bookCostJC 
{
        public static void main(String[] args) 
        {

            Scanner input = new Scanner(System.in);
            char again;

            do {
                System.out.print("Enter number of Be Prepared books: ");
                int bp = input.nextInt();

                System.out.print("Enter number of Next Best books: ");
                int nb = input.nextInt();

                int totalBooks = bp + nb;
                double total;

            
                if (bp == 1 && nb == 1) {
                    total = 35.95;
                }
                else if (totalBooks >= 12) {
                    total = totalBooks * 12.75;
                }
                else if (totalBooks >= 3) {
                    total = totalBooks * 13.95;
                }
                else {
                    total = (bp * 15.95) + (nb * 21.95);
                }

                System.out.printf("Total cost: $%.2f\n", total);

                System.out.print("Do you want to run again? (y for yes, n for no): ");
                again = input.next().charAt(0);

                System.out.println();

            } while (again == 'y' || again == 'Y');

            System.out.println("Program ended.");
        }
        
}
