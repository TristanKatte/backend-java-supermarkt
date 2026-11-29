import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        List<Product> productsHalbertEijn = new ArrayList<>();
        productsHalbertEijn.add(new Product("bread", 2.50, 10));
        productsHalbertEijn.add(new Product("cheese", 4.75, 5));
        productsHalbertEijn.add(new Product("fruit", 1.20, 20));
        productsHalbertEijn.add(new Product("toilet paper", 3.99, 8));
        productsHalbertEijn.add(new Product("soda", 1.99, 2));

        List<Product> productsCaldi = new ArrayList<>();
        productsCaldi.add(new Product("bread", 4.50, 8));
        productsCaldi.add(new Product("cheese", 2.75, 8));
        productsCaldi.add(new Product("fruit", 2.20, 30));
        productsCaldi.add(new Product("toilet paper", 6.99, 16));
        productsCaldi.add(new Product("milk", 1.10, 12));

        List<Product> productsDumbo = new ArrayList<>();
        productsDumbo.add(new Product("bread", 5.50, 15));
        productsDumbo.add(new Product("cheese", 6.85, 9));
        productsDumbo.add(new Product("fruit", 3.20, 15));
        productsDumbo.add(new Product("toilet paper", 8.99, 14));
        productsDumbo.add(new Product("lemonade", 0.99, 5));

        Map<String, SuperMarket> superMarkets = new HashMap<>();
        superMarkets.put("halbert eijn", new SuperMarket("Halbert Eijn", productsHalbertEijn));
        superMarkets.put("caldi", new SuperMarket("Caldi", productsCaldi));
        superMarkets.put("dumbo", new SuperMarket("Dumbo", productsDumbo));

        Scanner scanner = new Scanner(System.in);

        System.out.println("What is your name?");
        String name = scanner.nextLine();
        Customer customer = new Customer(name);

        while (true) {
            System.out.println("\nWhat do you want to do?");
            System.out.println("1 - Pick a supermarket");
            System.out.println("2 - buy a product");
            System.out.println("3 - restock a product");
            System.out.println("4 - exit");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Which supermarket do you want to go to?");
                    System.out.println("Pick one of the following:");
                    System.out.println("- Halbert Eijn");
                    System.out.println("- Dumbo");
                    System.out.println("- Caldi");
                    String superMarketChoice = scanner.nextLine().toLowerCase();

                    SuperMarket chosen = superMarkets.get(superMarketChoice);
                    if (chosen == null) {
                        System.out.println("We don't know that supermarket.");
                        break;
                    }

                    customer.goToSupermarket(chosen);
                    System.out.println("You are now at " + chosen.name + ".");
                    break;
                case 2:
                    if (customer.superMarket == null) {
                        System.out.println("Pick a supermarket first.");
                        break;
                    }

                    System.out.println("Which product do you want to buy from " + customer.superMarket.name + "?");
                    String productName = scanner.nextLine();

                    System.out.println("How many do you want to buy?");
                    int amount = scanner.nextInt();
                    scanner.nextLine();

                    customer.buyItem(productName, amount);
                    break;
                case 3:
                    System.out.println("Which supermarket do you want to restock?");
                    System.out.println("Pick one of the following:");
                    System.out.println("- Halbert Eijn");
                    System.out.println("- Dumbo");
                    System.out.println("- Caldi");
                    String restockChoice = scanner.nextLine().toLowerCase();

                    SuperMarket restockMarket = superMarkets.get(restockChoice);
                    if (restockMarket == null) {
                        System.out.println("We don't know that supermarket.");
                        break;
                    }

                    System.out.println("Which product do you want to restock in " + restockMarket.name + "?");
                    String restockProduct = scanner.nextLine();

                    System.out.println("How many do you want to add?");
                    int restockAmount = scanner.nextInt();
                    scanner.nextLine();

                    restockMarket.restockItem(restockProduct, restockAmount);
                    break;
                case 4:
                    System.out.println("Goodbye, " + name + "!");
                    return;
                default:
                    System.out.println("That is not a valid option, choose 1 to 4.");
                    break;
            }
        }

    }
}
