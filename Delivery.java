package ass2;

public class Delivery {
    private Order order;
    private String deliveryStatus; // Preparing, Out for Delivery, Delivered

    public Delivery(Order order) {
        this.order = order;
        this.deliveryStatus = "Preparing";
    }

    public void updateStatus(String status) {
        deliveryStatus = status;
        System.out.println("Delivery status: " + deliveryStatus);
    }

    public void trackDelivery() {
        System.out.println("Current delivery status: " + deliveryStatus);
    }
}