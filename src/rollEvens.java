public class rollEvens 
{
    public static void main(String[]args)
    {
        int count = 0;
        int roll1 = 1;
        int roll2 = 1;

        while(!(roll1 % 2 == 0 && roll2 % 2 == 0))
        {
            roll1 = (int)(Math.random()*6)+1;
            roll2 = (int)(Math.random()*6)+1;

            System.out.println("Rolls: " + roll1 + ", " + roll2);
            count++;
        }

        System.out.println("The number of rolls to achieve two evens is " + count);
    }    
}
