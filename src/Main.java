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

        // TIJDELIJK
        Customer customer = new Customer("Test");
        customer.buyItem("bread", 1);
        customer.goToSupermarket(superMarkets.get("dumbo"));
        customer.buyItem("bread", 2);
        customer.buyItem("BREAD", 1);
        customer.buyItem("milk", 1);
        customer.buyItem("bread", 999);

        // TIJDELIJK: test restockItem
        SuperMarket dumbo = superMarkets.get("dumbo");
        dumbo.restockItem("bread", 10);
        dumbo.restockItem("milk", 5);
        customer.buyItem("bread", 999);
    }
}
