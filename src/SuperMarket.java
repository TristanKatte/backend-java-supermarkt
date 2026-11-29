import java.util.ArrayList;
import java.util.List;

public class SuperMarket {
    String name;
    List<Product> products;

    public SuperMarket(String name, List<Product> products) {
        this.name = name;

        if (products == null) {
            this.products = new ArrayList<>();
        } else {
            this.products = products;
        }
    }

    void buyItem(Product product, int amount) {
        if (amount <= product.amount) {
            product.amount -= amount;
            double totalPrice = amount * product.price;

            IO.println("You bought " + amount + " " + product.name + " for " + totalPrice + " euro");
        } else {
            IO.println("You cannot buy " + amount + " " + product.name + ", we only have " + product.amount + " " + product.name + " in stock.");
        }
    }

    void restockItem(String productName, int amount) {
        for (Product product : this.products) {
            if (product.name.equalsIgnoreCase(productName)) {
                product.amount += amount;
                IO.println("Restocked " + amount + " "+ product.name + ". New stock: " + product.amount);
                return;
            }
        }

        IO.println(name + " does not sell " + productName);
    }
}
