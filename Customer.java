package ass2;
public class Customer {
    private String name;
    private Cart cart;

    public Customer(String name) {
        this.name = name;
        this.cart = new Cart();
    }

    public Cart getCart() { return cart; }
    public String getName() { return name; }
}