package ass2;
import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private String name;
    private String address;
    private List<MenuItem> menuItems;

    public Restaurant(String name, String address) {
        this.name = name;
        this.address = address;
        this.menuItems = new ArrayList<>();
    }

    public void addMenuItem(MenuItem item) {
        menuItems.add(item);
    }

    public void displayMenu() {
        System.out.println("Menu for " + name + ":");
        for (MenuItem item : menuItems) {
            System.out.println(item);
        }
    }

    public List<MenuItem> getMenuItems() { return menuItems; }
    public String getName() { return name; }
}