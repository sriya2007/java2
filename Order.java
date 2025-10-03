package ass2;
public class Order {
    private Cart cart;
    private String status; // Pending, Confirmed, Dispatched, Delivered

    public Order(Cart cart) {
        this.cart = cart;
        this.status = "Pending";
    }

    public void placeOrder() {
        if (cart.getItems().isEmpty()) {
            System.out.println("Cart is empty. Cannot place order.");
        } else {
            status = "Confirmed";
            System.out.println("Order placed successfully! Total: $" + cart.calculateTotal());
        }
    }

    public void updateStatus(String status) {
        this.status = status;
        System.out.println("Order status updated to: " + status);
    }

    public String getStatus() { return status; }
}