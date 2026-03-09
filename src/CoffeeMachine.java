import java.util.Scanner;

public class CoffeeMachine {
    Scanner sc = new Scanner(System.in);
    int water = 400;
    int milk = 540;
    int coffee = 120;
    int cups = 9;
    int money = 550;
    int cupsMade = 0;

    public void buy() {
        System.out.println("What do you want to buy? " +
                "1 - espresso, " +
                "2 - latte, " +
                "3 - cappuccino, " +
                "back - to main menu: ");
        String choice = sc.next();

        switch (choice) {
            case "1":
                if (water < 250) {
                    System.out.println("Sorry, not enough water!");
                } else if (coffee < 16) {
                    System.out.println("Sorry, not enough coffee beans!");
                } else if (cups < 1) {
                    System.out.println("Sorry, not enough disposable cups!");
                } else {
                    System.out.println("I have enough resources, making you a coffee!");

                    water -= 250;
                    coffee -= 16;
                    cups--;
                    money += 4;
                    cupsMade++;
                }
                break;
            case "2":
                if (water < 350) {
                    System.out.println("Sorry, not enough water!");
                } else if (milk < 75) {
                    System.out.println("Sorry, not enough milk!");
                } else if (coffee < 20) {
                    System.out.println("Sorry, not enough coffee beans!");
                } else if (cups < 1) {
                    System.out.println("Sorry, not enough disposable cups!");
                } else {
                    System.out.println("I have enough resources, making you a coffee!");

                    water -= 350;
                    milk -= 75;
                    coffee -= 20;
                    cups -= 1;
                    money += 7;
                    cupsMade++;
                }
                break;
            case "3":
                if (water < 200) {
                    System.out.println("Sorry, not enough water!");
                } else if (milk < 100) {
                    System.out.println("Sorry, not enough milk!");
                } else if (coffee < 12) {
                    System.out.println("Sorry, not enough coffee beans!");
                } else if (cups < 1) {
                    System.out.println("Sorry, not enough disposable cups!");
                } else {
                    System.out.println("I have enough resources, making you a coffee!");

                    water -= 200;
                    milk -= 100;
                    coffee -= 12;
                    cups -= 1;
                    money += 6;
                    cupsMade++;
                }
                break;
            case "back":
                break;
        }
    }

    public void fill() {
        System.out.println("Write how many ml of water you want to add:");
        int waterAdded = sc.nextInt();
        System.out.println("Write how many ml of milk you want to add:");
        int milkAdded = sc.nextInt();
        System.out.println("Write how many g of coffee beans you want to add:");
        int coffeeAdded = sc.nextInt();
        System.out.println("Write how many disposable cups you want to add:");
        int cupsAdded = sc.nextInt();

        water += waterAdded;
        milk += milkAdded;
        coffee += coffeeAdded;
        cups += cupsAdded;
    }

    public void take() {
        System.out.println("I gave you $" + money);
        money -= money;
    }

    public void remaining() {
        System.out.printf("""    
                %nThe coffee machine has:
                %d ml of water
                %d ml of milk
                %d g of coffee beans
                %d disposable cups
                $%d of money\s
                %n""", water, milk, coffee, cups, money);
    }

    public void clean() {
        cupsMade = 0;
        System.out.println("I have been cleaned!");
    }
}
