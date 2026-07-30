public class piggyBankJC {

    private int numPennies;
    private int numNickels;
    private int numDimes;
    private int numQuarters;

    
    public piggyBankJC() {
        numPennies = 0;
        numNickels = 0;
        numDimes = 0;
        numQuarters = 0;
    }

    
    public piggyBankJC(int pennies, int nickels, int dimes, int quarters) {
        numPennies = pennies;
        numNickels = nickels;
        numDimes = dimes;
        numQuarters = quarters;
    }

    
    public int getPennies() {
        return numPennies;
    }

    public int getNickels() {
        return numNickels;
    }

    public int getDimes() {
        return numDimes;
    }

    public int getQuarters() {
        return numQuarters;
    }

    
    public void addCoins(int pennies, int nickels, int dimes, int quarters) {
        numPennies += pennies;
        numNickels += nickels;
        numDimes += dimes;
        numQuarters += quarters;
    }

    public void addPennies(int pennies) {
        numPennies += pennies;
    }

    public void addNickels(int nickels) {
        numNickels += nickels;
    }

    public void addDimes(int dimes) {
        numDimes += dimes;
    }

    public void addQuarters(int quarters) {
        numQuarters += quarters;
    }

    public double getTotalValue() {
        return (numPennies * 0.01) +
               (numNickels * 0.05) +
               (numDimes * 0.10) +
               (numQuarters * 0.25);
    }

    
    public static void main(String[] args) {

        piggyBankJC bank1 = new piggyBankJC();

        bank1.addCoins(10, 5, 3, 2);

        System.out.println("Pennies: " + bank1.getPennies());
        System.out.println("Nickels: " + bank1.getNickels());
        System.out.println("Dimes: " + bank1.getDimes());
        System.out.println("Quarters: " + bank1.getQuarters());
        System.out.println("Total Value: $" + bank1.getTotalValue());

        piggyBankJC bank2 = new piggyBankJC(20, 10, 5, 4);
        System.out.println("\nBank2 Total: $" + bank2.getTotalValue());
    }
}