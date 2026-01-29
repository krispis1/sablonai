package state;

public class StateDemo {

    public static void main(String[] args) {
        successfulOrderLifecycle();
//        invalidTransitions();
    }

    private static void successfulOrderLifecycle() {
        Order order = new Order("ORDER_FULL");
        printOrderState(order);

        order.confirm();
        printOrderState(order);

        order.ship();
        printOrderState(order);

        order.deliver();
        printOrderState(order);
    }

    private static void invalidTransitions() {
        Order order = new Order("ORDER_INVALID");
        printOrderState(order);

        order.ship();
        printOrderState(order);

        order.deliver();
        printOrderState(order);

        order.confirm();
        printOrderState(order);

        order.deliver();
        printOrderState(order);

        order.ship();
        order.deliver();
        printOrderState(order);

        order.confirm();
        order.ship();
        order.cancel();
        printOrderState(order);
    }

    private static void printOrderState(Order order) {
        System.out.println(">> " + order.toString());
    }
}
