package state;

public class PendingState implements OrderState {

    @Override
    public void confirm(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Confirming order...");
        order.setState(new ConfirmedState());
        System.out.println("Order " + order.getOrderId() + ": Order confirmed successfully.");
    }

    @Override
    public void ship(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Cannot ship - order must be confirmed first.");
    }

    @Override
    public void deliver(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Cannot deliver - order must be shipped first.");
    }

    @Override
    public void cancel(Order order) {
        System.out.println("Order " + order.getOrderId() + ": Cancelling pending order...");
        order.setState(new CancelledState());
        System.out.println("Order " + order.getOrderId() + ": Order cancelled successfully.");
    }

    @Override
    public String getStateName() {
        return "Pending";
    }
}
