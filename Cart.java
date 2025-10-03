package ass2;
import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<CartItem> items;

    public Cart() { this.items = new ArrayList<>(); }

    public void addItem(MenuItem menuItem, int quantity) {
        if (menuItem.isAvailable()) {
            items.add(new CartItem(menuItem, quantity));
            System.out.println(quantity + " " + menuItem.getName() + "(s) added to cart.");
        } else {
            System.out.println(menuItem.getName() + " is not available.");
        }
    }

    public void viewCart() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty.");
        } else {
            for (CartItem item : items) {
                System.out.println(item);
            }
        }
    }

    public double calculateTotal() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getTotal();
        }
        return total;
    }

    public List<CartItem> getItems() { return items; }
}