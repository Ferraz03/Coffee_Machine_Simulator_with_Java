import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CoffeeMachine maquine1 = new CoffeeMachine();

        while (true) {
            System.out.println("Write action (buy, fill, take, clean,  remaining, exit):");
            String action = sc.next();

            switch (action) {
                case "buy":
                    if (maquine1.cupsMade >= 10) {
                        System.out.println("I need cleaning!");
                    } else {
                        maquine1.buy();
                    }
                    break;
                case "fill":
                    maquine1.fill();
                    break;
                case "take":
                    maquine1.take();
                    break;
                case "remaining":
                    maquine1.remaining();
                    break;
                case "clean":
                    maquine1.clean();
                    break;
                case "exit":
                    return;
            }
        }
    }
}