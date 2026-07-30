import java.util.Scanner;

// ================= DOUGH CLASS =================
class DoughSupply {
  private int amount;

  DoughSupply(int amt) {
    amount = amt;
  }

  void useDough(int used) {
    amount -= used;
  }

  void restock(int amt) {
    amount += amt;
  }

  int getAmount() {
    return amount;
  }
}

// ================= PIZZA PARLOR =================
class PizzaParlor {

  // pizza counters
  private int myNumCheesePizzas;
  private int myNumPeppPizzas;
  private int myNumVegPizzas;
  private int myNumMeatLoverPizzas;

  // supplies
  private int myCheeseSupply;
  private int myPepperoniSupply;
  private int myVeggieSupply;
  private int mySausageSupply;
  private int myBaconSupply;
  private int myChickenSupply;

  private DoughSupply myDough;

  // money
  private double myRevenue;
  private double myOrigAcctBal;

  // system
  private int loyaltyPoints;

  // ================= DEFAULT CONSTRUCTOR =================
  public PizzaParlor() {
    myNumCheesePizzas = 0;
    myNumPeppPizzas = 0;
    myNumVegPizzas = 0;
    myNumMeatLoverPizzas = 0;

    myCheeseSupply = 100;
    myPepperoniSupply = 100;
    myVeggieSupply = 100;

    mySausageSupply = 100;
    myChickenSupply = 100;
    myBaconSupply = 100;

    myDough = new DoughSupply(500);

    myRevenue = 0;
    myOrigAcctBal = 1000;

    loyaltyPoints = 0;
  }

  // ================= OVERLOADED CONSTRUCTOR =================
  public PizzaParlor(int cheese, int pep, int veg, int dough,
                    int sausage, int chicken, int bacon, double bank) {

    this(); // call default first

    myCheeseSupply = cheese;
    myPepperoniSupply = pep;
    myVeggieSupply = veg;

    mySausageSupply = sausage;
    myChickenSupply = chicken;
    myBaconSupply = bacon;

    myDough = new DoughSupply(dough);
    myOrigAcctBal = bank;
  }

  // ================= MUTATORS =================
  public void setCheeseSupply(int val) { myCheeseSupply = val; }
  public void setPepperoniSupply(int val) { myPepperoniSupply = val; }
  public void setVeggieSupply(int val) { myVeggieSupply = val; }

  // ================= ACCESSORS =================
  public int getCheeseSupply() { return myCheeseSupply; }
  public int getPepperoniSupply() { return myPepperoniSupply; }
  public int getVeggieSupply() { return myVeggieSupply; }
  public double getRevenue() { return myRevenue; }

  // ================= ORDER METHODS =================

  void orderCheese() {
    if (myCheeseSupply < 12 || myDough.getAmount() < 16) {
      System.out.println("Not enough ingredients for cheese pizza!");
      return;
    }

    myNumCheesePizzas++;
    myRevenue += 8;
    myCheeseSupply -= 12;
    myDough.useDough(16);

    loyaltyPoints++;
    checkSupplies();
    checkRewards();
  }

  void orderCheese(int num) {
    for (int i = 0; i < num; i++) orderCheese();
  }

  void orderPepperoni() {
    if (myCheeseSupply < 8 || myPepperoniSupply < 6 || myDough.getAmount() < 16) {
      System.out.println("Not enough ingredients!");
      return;
    }

    myNumPeppPizzas++;
    myRevenue += 10;
    myCheeseSupply -= 8;
    myPepperoniSupply -= 6;
    myDough.useDough(16);

    loyaltyPoints++;
    checkSupplies();
    checkRewards();
  }

  void orderPepperoni(int num) {
    for (int i = 0; i < num; i++) orderPepperoni();
  }

  void orderVeggie() {
    if (myCheeseSupply < 8 || myVeggieSupply < 12 || myDough.getAmount() < 16) {
      System.out.println("Not enough ingredients!");
      return;
    }

    myNumVegPizzas++;
    myRevenue += 11;
    myCheeseSupply -= 8;
    myVeggieSupply -= 12;
    myDough.useDough(16);

    loyaltyPoints++;
    checkSupplies();
    checkRewards();
  }

  void orderVeggie(int num) {
    for (int i = 0; i < num; i++) orderVeggie();
  }

  void orderMeatLover() {
    if (myCheeseSupply < 10 || myChickenSupply < 10 ||
        myBaconSupply < 10 || mySausageSupply < 10 ||
        myPepperoniSupply < 10 || myDough.getAmount() < 16) {

      System.out.println("Not enough ingredients!");
      return;
    }

    myNumMeatLoverPizzas++;
    myRevenue += 18;

    myCheeseSupply -= 10;
    myChickenSupply -= 10;
    myBaconSupply -= 10;
    mySausageSupply -= 10;
    myPepperoniSupply -= 10;

    myDough.useDough(16);

    loyaltyPoints++;
    checkSupplies();
    checkRewards();
  }

  void orderMeatLover(int num) {
    for (int i = 0; i < num; i++) orderMeatLover();
  }

  // ================= UNIQUE FEATURE =================
  void checkRewards() {
    if (loyaltyPoints >= 10) {
      System.out.println("Free cheese pizza + $5 bonus!");

      myNumCheesePizzas++;
      myRevenue += 5; // bonus money feature
      myCheeseSupply -= 12;
      myDough.useDough(16);

      loyaltyPoints = 0;
    }
  }

  // ================= RESTOCK =================
  void checkSupplies() {
    if (myCheeseSupply < 50) {
      myCheeseSupply += 200;
      myOrigAcctBal -= 50;
    }

    if (myPepperoniSupply < 50) {
      myPepperoniSupply += 100;
      myOrigAcctBal -= 40;
    }

    if (myDough.getAmount() < 100) {
      myDough.restock(500);
      myOrigAcctBal -= 60;
    }
  }

  // ================= toString =================
  public String toString() {
    return "\n===== PizzaParlor Report =====\n"
        + "Cheese: " + myNumCheesePizzas + "\n"
        + "Pepperoni: " + myNumPeppPizzas + "\n"
        + "Veggie: " + myNumVegPizzas + "\n"
        + "Meat Lovers: " + myNumMeatLoverPizzas + "\n"
        + "Cheese Supply: " + myCheeseSupply + "\n"
        + "Pepperoni Supply: " + myPepperoniSupply + "\n"
        + "Veggie Supply: " + myVeggieSupply + "\n"
        + "Dough: " + myDough.getAmount() + "\n"
        + "Revenue: $" + myRevenue + "\n"
        + "Bank: $" + (myOrigAcctBal + myRevenue);
  }
}

// ================= TESTER =================
public class PizzaTesterJC {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    
    PizzaParlor diner = new PizzaParlor();
    diner.orderCheese(2);
    diner.orderPepperoni(1);

    System.out.println("Hardcoded starter object:");
    System.out.println(diner);

    
    System.out.println("\nCreate your own PizzaParlor:");

    System.out.print("Cheese: ");
    int cheese = sc.nextInt();

    System.out.print("Pepperoni: ");
    int pep = sc.nextInt();

    System.out.print("Veggie: ");
    int veg = sc.nextInt();

    System.out.print("Dough: ");
    int dough = sc.nextInt();

    System.out.print("Sausage: ");
    int sausage = sc.nextInt();

    System.out.print("Chicken: ");
    int chicken = sc.nextInt();

    System.out.print("Bacon: ");
    int bacon = sc.nextInt();

    System.out.print("Bank: ");
    double bank = sc.nextDouble();

    diner = new PizzaParlor(cheese, pep, veg, dough, sausage, chicken, bacon, bank);

    boolean running = true;

    while (running) {
      System.out.println("\n1 Cheese  2 Pepperoni  3 Veggie  4 Meat  5 Report  6 Exit");
      int choice = sc.nextInt();

      if (choice == 1) diner.orderCheese(sc.nextInt());
      else if (choice == 2) diner.orderPepperoni(sc.nextInt());
      else if (choice == 3) diner.orderVeggie(sc.nextInt());
      else if (choice == 4) diner.orderMeatLover(sc.nextInt());
      else if (choice == 5) System.out.println(diner);
      else if (choice == 6) running = false;
    }

    sc.close();
  }
}