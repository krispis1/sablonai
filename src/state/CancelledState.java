package state;

public class CancelledState implements OrderState {

    @Override
    public void confirm(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Cannot confirm - order has been cancelled.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Cannot ship - order has been cancelled.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Cannot deliver - order has been cancelled.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Order is already cancelled.");
    }

    @Override
    public String getStateName() {
        return "Cancelled";
    }
}
