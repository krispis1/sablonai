package state;

public class ConfirmedState implements OrderState {

    @Override
    public void confirm(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Order is already confirmed.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Shipping order...");
        order.setState(new ShippedState());
        System.out.println("Order " + order.getOrderId() + ": Order shipped successfully.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Cannot deliver - order must be shipped first.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Cancelling confirmed order...");
        order.setState(new CancelledState());
        System.out.println("Order " + order.getOrderId() + ": Order cancelled successfully.");
    }

    @Override
    public String getStateName() {
        return "Confirmed";
    }
}
