public class roll 
{
    public static void main(String[]args)
    {
            int roll1 = 1;
            int roll2 = 2;
            int roll3 = 3;
            int count = 1;
            

        while(!(roll1 == roll2 && roll2 == roll3))
        {
             roll1 = (int)(Math.random()*6)+1;
             roll2 = (int)(Math.random()*6)+1;
             roll3 = (int)(Math.random()*6)+1;
             count++;

             System.out.println("Rolls: " + roll1 + ", " + roll2 + ", " + roll3);
            
        }
        System.out.println("The number of rolls it took to get a 3 of a kind was " + count + ".");
        
        
    }
        

}   

