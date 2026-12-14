enum Seafood {
    SHRIMP("Shrimp", 12.00),
    CRAB_LEGS("Crab legs", 24.00),
    LOBSTER("Lobster", 30.00);

    private final String name;
    private final double price;

    Seafood(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

interface PricedOrder {
    double calculateTotal();
}

class SeafoodOrder implements PricedOrder {
    private final Seafood item;
    private final int quantity;

    public SeafoodOrder(Seafood item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    @Override
    public double calculateTotal() {
        return item.getPrice() * quantity;
    }

    public double calculateTotal(double discountPercent) {
        return calculateTotal() * (1 - discountPercent / 100);
    }
}

public class SeafoodOrderApp {
    public static void main(String[] args) {
        Seafood item = Seafood.CRAB_LEGS;
        int quantity = 2;
        double discountPercent = 10;

        SeafoodOrder order = new SeafoodOrder(item, quantity);
        PricedOrder pricedOrder = order;

        System.out.printf("Order: %d portions of %s%n", quantity, item.getName());
        System.out.printf("Regular total: $%.2f%n", pricedOrder.calculateTotal());
        System.out.printf("Total with %.0f%% off: $%.2f%n",
                discountPercent, order.calculateTotal(discountPercent));
    }
}