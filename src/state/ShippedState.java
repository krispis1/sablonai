package state;

public class ShippedState implements OrderState {

    @Override
    public void confirm(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Order is already confirmed.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Order is already shipped.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Delivering order...");
        order.setState(new DeliveredState());
        System.out.println("Order " + order.getOrderId() + ": Order delivered successfully.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Cannot cancel - order has already been shipped.");
    }

    @Override
    public String getStateName() {
        return "Shipped";
    }
}
