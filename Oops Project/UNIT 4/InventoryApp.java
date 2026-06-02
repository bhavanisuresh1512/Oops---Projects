import java.util.*;

class ItemNotFoundException extends Exception {
    public ItemNotFoundException(String message) {
        super(message);
    }
}

class Item {

    String name;
    Stack<Integer> stock;

    Item(String name) {
        this.name = name;
        stock = new Stack<>();
    }

    void addStock(int qty) {
        stock.push(qty);
        System.out.println(qty + " units added to " + name);
    }

    void removeStock() throws ItemNotFoundException {
        if (stock.isEmpty()) {
            throw new ItemNotFoundException("No stock available for " + name);
        }
        int removed = stock.pop();
        System.out.println(removed + " units removed from " + name);
    }

    void display() {
        System.out.println(name + " Stock: " + stock);
    }
}

class Inventory {

    HashMap<String, Item> items = new HashMap<>();

    void addItem(String name, int qty) {
        Item item;

        if (items.containsKey(name)) {
            item = items.get(name);
        } else {
            item = new Item(name);
            items.put(name, item);
        }

        item.addStock(qty);
    }

    void removeItem(String name) {
        try {
            if (!items.containsKey(name)) {
                throw new ItemNotFoundException("Item not found");
            }

            Item item = items.get(name);
            item.removeStock();

        } catch (ItemNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    void displayInventory() {

        if (items.isEmpty()) {
            System.out.println("Inventory is empty");
            return;
        }

        for (Item i : items.values()) {
            i.display();
        }
    }
}

public class InventoryApp {   // 👈 matches file name

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Inventory inventory = new Inventory();
        int choice = 0;

        while (choice != 4) {

            System.out.println("\n1. Add Item");
            System.out.println("2. Remove Item");
            System.out.println("3. Display Inventory");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter item name: ");
                String name = sc.nextLine();

                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();
                sc.nextLine();

                inventory.addItem(name, qty);
            } 
            else if (choice == 2) {

                System.out.print("Enter item name: ");
                String name = sc.nextLine();

                inventory.removeItem(name);
            } 
            else if (choice == 3) {

                inventory.displayInventory();
            } 
            else if (choice == 4) {

                System.out.println("Exiting...");
            } 
            else {

                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}