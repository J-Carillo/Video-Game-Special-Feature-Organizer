public class Greetings2 
{
    public static void main(String[]args)
    {
        EasyReader console = new EasyReader();   
        System.out.print("Enter your first name: ");
        String firstName = console.readLine();
        System.out.print("Enter your last name: ");
        String lastName = console.readLine();
        System.out.println("Hello, " + firstName + " " + lastName + "!");
    }    
}
