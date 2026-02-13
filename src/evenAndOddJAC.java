public class evenAndOddJAC 
{ 
    public static void main(String[]args)
    {
        int [] numberList = {1, 56, 67, 13, 29, 100, 99, 68, 77, 10};
        int[] evens = new int[numberList.length];
        int[] odds = new int[numberList.length];

        int evenCount = 0;
        int oddCount = 0;
        
         
        for(int i = 0; i < numberList.length; i++)
        {

            if(numberList[i] % 2 == 0)
            {
                evens[evenCount] = numberList[i];
                evenCount++;
            }
            else if(numberList[i] % 2 == 1)
            {
                odds[oddCount] = numberList[i];
                oddCount++;
            }
        }

        System.out.print("List of Numbers: ");
        for(int i = 0; i < numberList.length; i++)
        {
            System.out.print(numberList[i] + " ");
        }
        
        System.out.println();

        System.out.print("Even Numbers: ");
        for(int i = 0; i < evenCount; i++)
        {
            System.out.print(evens[i] + " ");
        }

        System.out.println();

        System.out.print("Odd Numbers: ");
        for(int i = 0; i < oddCount; i++)
        {
            System.out.print(odds[i] + " ");
        }

        
       

    }
}
