public class Customer {
    String name;
    SuperMarket superMarket;

    public Customer(String name) {
        this.name = name;
    }

    void buyItem(String productName, int amount) {
        if (this.superMarket == null) {
            IO.println("Select a supermarket to go to first");
            return;
        }

        for (Product product : superMarket.products) {
            if (product.name.equalsIgnoreCase(productName)) {
                superMarket.buyItem(product, amount);
                return;
            }
        }

        IO.println(superMarket.name + " does not sell " + productName);
    }

    void goToSupermarket(SuperMarket superMarket) {
        this.superMarket = superMarket;
    }
}
