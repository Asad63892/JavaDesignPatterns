public class MainFig4 {

    public static void main(String[] args) {

        // Creating orders with different shipping methods
        Order order1 = new Order(5.0, new GroundShipping());
        Order order2 = new Order(3.0, new AirShipping());

        order1.printShippingDetails();
        System.out.println("---");
        order2.printShippingDetails();
    }
}

/* ---------------------- SHIPPING INTERFACE ---------------------- */

interface Shipping {
    double calculateCost(double weight);
    String deliveryTime();
}

/* ---------------------- SHIPPING TYPES ---------------------- */

class GroundShipping implements Shipping {
    @Override
    public double calculateCost(double weight) {
        return weight * 10;
    }

    @Override
    public String deliveryTime() {
        return "5-7 Business Days";
    }
}

class AirShipping implements Shipping {
    @Override
    public double calculateCost(double weight) {
        return weight * 25;
    }

    @Override
    public String deliveryTime() {
        return "1-2 Business Days";
    }
}

/* ---------------------- ORDER CLASS ---------------------- */

class Order {
    private double weight;
    private Shipping shippingMethod;

    public Order(double weight, Shipping shippingMethod) {
        this.weight = weight;
        this.shippingMethod = shippingMethod;
    }

    public void printShippingDetails() {
        System.out.println("Cost: $" + shippingMethod.calculateCost(weight));
        System.out.println("Delivery Time: " + shippingMethod.deliveryTime());
    }
}
