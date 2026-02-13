public class separateCharacters 
{
    public static void main(String[] args) 
    {
        char[] list = {'0','Z','1','a','f','4','G','J','y','r'};

        char[] numbers = new char[list.length];
        char[] upperCase = new char[list.length];
        char[] lowerCase = new char [list.length];

        int numCount = 0;
        int upperCount = 0;
        int lowerCount = 0;

        for(int i = 0; i < list.length; i++)
        {
            char array = list[i];
            if(array >= '0' && array <= '9')
            {
                numbers[numCount] = array;
                numCount++;
            }
            else if(array >= 'a' && array <= 'z')
            {
                lowerCase[lowerCount] = array;
                lowerCount++;
            }
            else if(array >= 'A' && array <= 'Z')
            {
                upperCase[upperCount] = array;
                upperCount++;
            }
        }

        System.out.print("Numbers: ");
        for(int i = 0; i < numCount; i++)
        {
            System.out.print(numbers[i] + " ");
        }
        
        System.out.println();

        System.out.print("Upper case: ");
        for(int i = 0; i < upperCount; i++)
        {
            System.out.print(upperCase[i] + " ");
        }

        System.out.println();

        System.out.print("Lower case: ");
        for(int i = 0; i < lowerCount; i++)
        {
            System.out.print(lowerCase[i] + " ");
        }
    }
}
