package state;

public class DeliveredState implements OrderState {

    @Override
    public void confirm(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Order has already been delivered - no further actions allowed.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Order has already been delivered - no further actions allowed.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Order has already been delivered.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Cannot cancel - order has already been delivered.");
    }

    @Override
    public String getStateName() {
        return "Delivered";
    }
}
