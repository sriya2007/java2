package ass2;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Restaurant> restaurants = new ArrayList<>();
        Customer customer = new Customer("Santhiya");
        boolean running = true;

        while (running) {
            System.out.println("\n=== Food Delivery Platform ===");
            System.out.println("1. Add Restaurant");
            System.out.println("2. Add Menu Item");
            System.out.println("3. Display Restaurants & Menus");
            System.out.println("4. Create Cart / Add Items");
            System.out.println("5. Place Order");
            
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Restaurant name: ");
                    String rName = sc.nextLine();
                    System.out.print("Address: ");
                    String rAddress = sc.nextLine();
                    restaurants.add(new Restaurant(rName, rAddress));
                    break;

                case 2:
                    if (restaurants.isEmpty()) {
                        System.out.println("No restaurants available.");
                        break;
                    }
                    System.out.println("Select Restaurant:");
                    for (int i = 0; i < restaurants.size(); i++)
                        System.out.println((i + 1) + ". " + restaurants.get(i).getName());
                    int rIndex = sc.nextInt() - 1;
                    sc.nextLine();

                    System.out.print("Menu item name: ");
                    String mName = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Available (true/false): ");
                    boolean available = sc.nextBoolean();
                    sc.nextLine();

                    restaurants.get(rIndex).addMenuItem(new MenuItem(mName, price, available));
                    break;

                case 3:
                    for (Restaurant r : restaurants) {
                        System.out.println("Restaurant: " + r.getName());
                        r.displayMenu();
                    }
                    break;

                case 4:
                    if (restaurants.isEmpty()) {
                        System.out.println("No restaurants to select from.");
                        break;
                    }
                    System.out.println("Select Restaurant to order from:");
                    for (int i = 0; i < restaurants.size(); i++)
                        System.out.println((i + 1) + ". " + restaurants.get(i).getName());
                    int restIndex = sc.nextInt() - 1;
                    sc.nextLine();
                    Restaurant selected = restaurants.get(restIndex);

                    selected.displayMenu();
                    System.out.print("Select menu item number: ");
                    int itemIndex = sc.nextInt() - 1;
                    sc.nextLine();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();
                    sc.nextLine();

                    customer.getCart().addItem(selected.getMenuItems().get(itemIndex), qty);
                    break;

                case 5:
                    Order order = new Order(customer.getCart());
                    order.placeOrder();
                    Delivery delivery = new Delivery(order);
                    delivery.trackDelivery();
                    break;

               

                case 6:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
        System.out.println("Exiting... Thank you!");
    }
}