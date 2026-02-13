public class printAndAverageSquares 
{
    public static void main(String[]args)
    {
        int sum = 0;
        int count = 10;
        int average = 0;

        while(count >= 2)
            {
                System.out.println(Math.pow(count,2));
                sum += Math.pow(count,2);
                count -= 2;
            }
        
        average = sum/5;
        System.out.println("The average is " + average);
    }    
}
