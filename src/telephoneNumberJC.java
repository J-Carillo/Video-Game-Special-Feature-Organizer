import java.util.Scanner;

public class telephoneNumberJC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter the original telephone number: ");
        String input = sc.nextLine();

        
        String cleanedNumber = "";
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if ((ch >= '0' && ch <= '9') || ch == '(' || ch == ')' || ch == '-') {
                cleanedNumber = cleanedNumber + ch;
            }
            
        }

        
        if (cleanedNumber.length() != 13) {
            System.out.println("Error! The original telephone number was not the correct length. ");
            
        }
        
        
        if (cleanedNumber.indexOf("(") != 0 || cleanedNumber.indexOf(")") != 4 || cleanedNumber.indexOf("-") != 8) {
            System.out.println("Error! The original telephone number did not have the parenthesis or dash in the correct position.");
            
        }
        else if (cleanedNumber.length() == 13 || cleanedNumber.indexOf("(") == 0 || cleanedNumber.indexOf(")") == 4 || cleanedNumber.indexOf("-") == 8)
        {
            String areaCode = cleanedNumber.substring(1, 4);
            String exchange = cleanedNumber.substring(5, 8);
            String lineNumber = cleanedNumber.substring(9, 13);

            System.out.println("Valid telephone number!");
            System.out.println("The original telephone number was " + input);
            System.out.println("The new telephone number was " + input);
            System.out.println("The area code is " + areaCode + ", the exchange is " + exchange + ", and the line number is " + lineNumber);
        
        }
        
        sc.close();
    }
}


    
