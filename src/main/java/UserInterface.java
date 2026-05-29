import java.util.Scanner;

public class UserInterface {

    private Scanner scanner = new Scanner(System.in);

    private Order currentOrder;

    public void display() {

        while (true) {
            showHomeScreen();
        }
    }

    private void showHomeScreen() {
        System.out.println("\n========================================");
        System.out.println("       Welcome to PIZZA-licious!");
        System.out.println("========================================");
        System.out.println("1) New Order");
        System.out.println("0) Exit");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":

                currentOrder = new Order();
                showOrderScreen();
                break;
            case "0":

                System.out.println("Thank you for visiting PIZZA-licious!");
                System.exit(0);
                break;
            default:

                System.out.println("Invalid choice. Please try again.");
                break;
        }
    }


    private void showOrderScreen() {
        while (true) {
            System.out.println("\n========================================");
            System.out.println("            YOUR ORDER");
            System.out.println("========================================");
            System.out.println("1) Add Pizza");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Garlic Knots");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.println("========================================");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addPizza();
                    break;
                case "2":
                    addDrink();
                    break;
                case "3":
                    addGarlicKnots();
                    break;
                case "4":
                    checkout();
                    return;
                case "0":

                    System.out.println("Order cancelled!");
                    currentOrder = null;
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    private void addPizza() {


        System.out.println("\n===== CHOOSE PIZZA SIZE =====");
        System.out.println("1) Personal 8\"  - $8.50");
        System.out.println("2) Medium  12\" - $12.00");
        System.out.println("3) Large   16\" - $16.50");
        System.out.print("Enter your choice: ");

        String sizeChoice = scanner.nextLine().trim();
        int size;


        if (sizeChoice.equals("1")) size = 8;
        else if (sizeChoice.equals("2")) size = 12;
        else size = 16;


        System.out.println("\n===== CHOOSE CRUST =====");
        System.out.println("1) Thin");
        System.out.println("2) Regular");
        System.out.println("3) Thick");
        System.out.println("4) Cauliflower");
        System.out.print("Enter your choice: ");

        String crustChoice = scanner.nextLine().trim();
        String crust;


        switch (crustChoice) {
            case "1": crust = "Thin"; break;         // thin crust
            case "2": crust = "Regular"; break;      // regular crust
            case "3": crust = "Thick"; break;        // thick crust
            case "4": crust = "Cauliflower"; break;  // cauliflower crust
            default: crust = "Regular"; break;       // default to regular
        }


        Pizza pizza = new Pizza(size, crust);


        System.out.println("\n===== CHOOSE SAUCE (FREE) =====");
        System.out.println("1) Marinara");
        System.out.println("2) Alfredo");
        System.out.println("3) Pesto");
        System.out.println("4) BBQ");
        System.out.println("5) Buffalo");
        System.out.println("6) Olive Oil");
        System.out.print("Enter your choice: ");

        String sauceChoice = scanner.nextLine().trim();
        String sauceName;


        switch (sauceChoice) {
            case "1": sauceName = "Marinara"; break;   // marinara
            case "2": sauceName = "Alfredo"; break;    // alfredo
            case "3": sauceName = "Pesto"; break;      // pesto
            case "4": sauceName = "BBQ"; break;        // bbq
            case "5": sauceName = "Buffalo"; break;    // buffalo
            case "6": sauceName = "Olive Oil"; break;  // olive oil
            default: sauceName = "Marinara"; break;    // default marinara
        }


        pizza.setSauce(new Sauce(sauceName));


        System.out.println("\n===== CHOOSE MEATS (PREMIUM) =====");
        System.out.println("1) Pepperoni");
        System.out.println("2) Sausage");
        System.out.println("3) Ham");
        System.out.println("4) Bacon");
        System.out.println("5) Chicken");
        System.out.println("6) Meatball");
        System.out.println("0) No Meat");
        System.out.print("Enter your choice: ");

        String meatChoice = scanner.nextLine().trim();


        if (!meatChoice.equals("0")) {
            String meatName;
            switch (meatChoice) {
                case "1": meatName = "Pepperoni"; break; // pepperoni
                case "2": meatName = "Sausage"; break;   // sausage
                case "3": meatName = "Ham"; break;       // ham
                case "4": meatName = "Bacon"; break;     // bacon
                case "5": meatName = "Chicken"; break;   // chicken
                case "6": meatName = "Meatball"; break;  // meatball
                default: meatName = "Pepperoni"; break;  // default pepperoni
            }

            System.out.print("Would you like extra " + meatName + "? (yes/no): ");
            boolean extraMeat = scanner.nextLine().trim().equalsIgnoreCase("yes");


            pizza.addTopping(new Meats(meatName, false));

            if (extraMeat) {

                pizza.addTopping(new Meats(meatName, true));
            }
        }

        System.out.println("\n===== CHOOSE CHEESE (PREMIUM) =====");
        System.out.println("1) Mozzarella");
        System.out.println("2) Parmesan");
        System.out.println("3) Ricotta");
        System.out.println("4) Goat Cheese");
        System.out.println("5) Buffalo");
        System.out.println("0) No Cheese");
        System.out.print("Enter your choice: ");

        String cheeseChoice = scanner.nextLine().trim();


        if (!cheeseChoice.equals("0")) {
            String cheeseName;
            switch (cheeseChoice) {
                case "1": cheeseName = "Mozzarella"; break;  // mozzarella
                case "2": cheeseName = "Parmesan"; break;    // parmesan
                case "3": cheeseName = "Ricotta"; break;     // ricotta
                case "4": cheeseName = "Goat Cheese"; break; // goat cheese
                case "5": cheeseName = "Buffalo"; break;     // buffalo
                default: cheeseName = "Mozzarella"; break;   // default mozzarella
            }


            System.out.print("Would you like extra " + cheeseName + "? (yes/no): ");
            boolean extraCheese = scanner.nextLine().trim().equalsIgnoreCase("yes");


            pizza.addTopping(new Cheese(cheeseName, false));

            if (extraCheese) {

                pizza.addTopping(new Cheese(cheeseName, true));
            }
        }

        System.out.println("\n===== CHOOSE REGULAR TOPPINGS (FREE) =====");
        System.out.println("1) Onions");
        System.out.println("2) Mushrooms");
        System.out.println("3) Bell Peppers");
        System.out.println("4) Olives");
        System.out.println("5) Tomatoes");
        System.out.println("6) Spinach");
        System.out.println("7) Basil");
        System.out.println("8) Pineapple");
        System.out.println("9) Anchovies");
        System.out.println("0) Done adding toppings");


        while (true) {
            System.out.print("Enter topping choice (0 when done): ");
            String toppingChoice = scanner.nextLine().trim();

            if (toppingChoice.equals("0")) break;

            String toppingName;
            switch (toppingChoice) {
                case "1": toppingName = "Onions"; break;       // onions
                case "2": toppingName = "Mushrooms"; break;    // mushrooms
                case "3": toppingName = "Bell Peppers"; break; // bell peppers
                case "4": toppingName = "Olives"; break;       // olives
                case "5": toppingName = "Tomatoes"; break;     // tomatoes
                case "6": toppingName = "Spinach"; break;      // spinach
                case "7": toppingName = "Basil"; break;        // basil
                case "8": toppingName = "Pineapple"; break;    // pineapple
                case "9": toppingName = "Anchovies"; break;    // anchovies
                default:
                    System.out.println("Invalid choice!");
                    continue;
            }


            pizza.addTopping(new RegularToppings(toppingName, false));
            System.out.println(toppingName + " added!");
        }

        System.out.print("\nWould you like stuffed crust? (yes/no): ");
        boolean stuffedCrust = scanner.nextLine().trim().equalsIgnoreCase("yes");
        pizza.setStuffedCrust(stuffedCrust);


        System.out.println("\n===== PIZZA SUMMARY =====");
        System.out.println(pizza.toString());


        currentOrder.addPizza(pizza);
        System.out.println("Pizza added to your order!");
    }


    private void addDrink() {

        System.out.println("\n===== CHOOSE DRINK SIZE =====");
        System.out.println("1) Small  - $2.00");
        System.out.println("2) Medium - $2.50");
        System.out.println("3) Large  - $3.00");
        System.out.print("Enter your choice: ");

        String sizeChoice = scanner.nextLine().trim();
        String drinkSize;


        switch (sizeChoice) {
            case "1": drinkSize = "Small"; break;
            case "2": drinkSize = "Medium"; break;
            case "3": drinkSize = "Large"; break;
            default: drinkSize = "Medium"; break;
        }


        System.out.println("\n===== CHOOSE DRINK FLAVOR =====");
        System.out.println("1) Coke");
        System.out.println("2) Diet Coke");
        System.out.println("3) Sprite");
        System.out.println("4) Orange Juice");
        System.out.println("5) Water");
        System.out.print("Enter your choice: ");

        String flavorChoice = scanner.nextLine().trim();
        String flavor;


        switch (flavorChoice) {
            case "1": flavor = "Coke"; break;
            case "2": flavor = "Diet Coke"; break;
            case "3": flavor = "Sprite"; break;
            case "4": flavor = "Orange Juice"; break;
            case "5": flavor = "Water"; break;
            default: flavor = "Coke"; break;
        }


        Drinks drink = new Drinks(drinkSize, flavor);
        currentOrder.addDrink(drink);
        System.out.println(drink + " added to your order!");
    }


    private void addGarlicKnots() {

        GarlicKnots knots = new GarlicKnots();
        currentOrder.addGarlicKnots(knots);
        System.out.println("Garlic Knots added to your order! - $1.50");
    }


    private void checkout() {


        if (!currentOrder.isValid()) {
            System.out.println("Your order is empty! Please add items first.");
            return;
        }


        System.out.println("\n" + currentOrder.toString());


        System.out.println("1) Confirm Order");
        System.out.println("0) Cancel Order");
        System.out.print("Enter your choice: ");

        String choice = scanner.nextLine().trim();

        if (choice.equals("1")) {

            ReceiptWriter.saveReceipt(currentOrder);
            System.out.println("Thank you for your order! Enjoy your pizza!");
            currentOrder = null;
        } else {

            System.out.println("Order cancelled!");
            currentOrder = null;
        }
    }
}






