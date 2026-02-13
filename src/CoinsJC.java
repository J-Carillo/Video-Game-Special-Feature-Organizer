public class CoinsJC 
{
    public static void main(String[]args)
    {
        int money = 97;
        int q = money/25;
        int quarterRemainder = money%25;
        int d = quarterRemainder/10;
        int dimeRemainder = quarterRemainder%10;
        int n = dimeRemainder/5;
        int nickelRemainder = dimeRemainder%5;
        int p = nickelRemainder/1;

        System.out.println(money + " cents" + " =>");
        System.out.println("Quarters: " + q);
        System.out.println("Dimes: " + d);
        System.out.println("Nickels: " + n);
        System.out.println("Pennies: " + p);
    }
}
