package state;

public class Order {
    private final String orderId;
    private OrderState currentState;

    public Order(String orderId) {
        this.orderId = orderId;
        this.currentState = new PendingState();
    }

    public void setState(OrderState state) {
        this.currentState = state;
    }

    public void confirm() {
        currentState.confirm(this);
    }

    public void ship() {
        currentState.ship(this);
    }

    public void deliver() {
        currentState.deliver(this);
    }

    public void cancel() {
        currentState.cancel(this);
    }

    public String getStateName() {
        return currentState.getStateName();
    }

    public String getOrderId() {
        return orderId;
    }

    public String toString() {
        return "Order[id=" + orderId + ", state=" + getStateName() + "]";
    }
}
