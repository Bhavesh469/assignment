// Shipping.java
interface Shipping {
    double getCost(Order order);
    String getDate(Order order);
}

// Ground.java
class Ground implements Shipping {
    public double getCost(Order order) {
        return order.getWeight() * 10;
    }

    public String getDate(Order order) {
        return "5-7 Business Days";
    }
}

// Air.java
class Air implements Shipping {
    public double getCost(Order order) {
        return order.getWeight() * 25;
    }

    public String getDate(Order order) {
        return "1-2 Business Days";
    }
}

// Order.java
class Order {
    private double weight;
    private Shipping shipping;

    public Order(double weight) {
        this.weight = weight;
    }

    public double getWeight() { return weight; }

    public void setShipping(Shipping shipping) {
        this.shipping = shipping;
    }

    public void printShippingDetails() {
        System.out.println("Cost: $" + shipping.getCost(this));
        System.out.println("Delivery Time: " + shipping.getDate(this));
    }
}

// MainFig4.java
public class task4 {
    public static void main(String[] args) {
        Order order = new Order(5.0);
        order.setShipping(new Ground());
        order.printShippingDetails();
    }
}
