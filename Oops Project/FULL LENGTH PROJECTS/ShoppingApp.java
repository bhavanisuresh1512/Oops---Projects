import java.util.*;

interface Payable {
    void pay(double amount);
}

abstract class Product {

    protected int id;
    protected String name;
    protected double price;

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public abstract void display();

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}

class Electronics extends Product {

    public Electronics(int id, String name, double price) {
        super(id, name, price);
    }

    public void display() {
        System.out.println(id + " | " + name + " | " + price + " | Electronics");
    }
}

class Clothing extends Product {

    public Clothing(int id, String name, double price) {
        super(id, name, price);
    }

    public void display() {
        System.out.println(id + " | " + name + " | " + price + " | Clothing");
    }
}

class Cart {

    private List<Product> items = new ArrayList<>();

    public void add(Product p) {
        items.add(p);
        System.out.println(p.getName() + " added to cart");
    }

    public double total() {
        double t = 0;
        for (Product p : items) {
            t += p.getPrice();
        }
        return t;
    }

    public void show() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty");
            return;
        }

        for (Product p : items) {
            System.out.println(p.getName() + " - " + p.getPrice());
        }

        System.out.println("Total: " + total());
    }
}

class User {

    private String name;
    private Cart cart;

    public User(String name) {
        this.name = name;
        cart = new Cart();
    }

    public Cart getCart() {
        return cart;
    }

    public String getName() {   // 👈 used to fix warning
        return name;
    }
}

class Payment implements Payable {

    public void pay(double amount) {
        System.out.println("Payment done: " + amount);
    }
}

class OrderProcessor extends Thread {

    private Cart cart;
    private Payable payment;
    private User user;

    public OrderProcessor(User user, Cart cart, Payable payment) {
        this.user = user;
        this.cart = cart;
        this.payment = payment;
    }

    public void run() {
        try {
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println("Processing interrupted");
        }

        System.out.println("\n--- Order Summary ---");
        System.out.println("Customer: " + user.getName());  // 👈 now name is used

        cart.show();
        payment.pay(cart.total());
        System.out.println("Order placed successfully!");
    }
}

public class ShoppingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List<Product> products = new ArrayList<>();
        products.add(new Electronics(1, "Laptop", 50000));
        products.add(new Electronics(2, "Phone", 20000));
        products.add(new Clothing(3, "Shirt", 1000));
        products.add(new Clothing(4, "Jeans", 2000));

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        User user = new User(name);

        System.out.println("Welcome, " + user.getName());  // 👈 fixes warning

        while (true) {

            System.out.println("\n1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.println("\nAvailable Products:");
                for (Product p : products) {
                    p.display();
                }

            } 
            else if (choice == 2) {

                System.out.print("Enter product id: ");
                int id = sc.nextInt();

                boolean found = false;

                for (Product p : products) {
                    if (p.id == id) {
                        user.getCart().add(p);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Product not found!");
                }

            } 
            else if (choice == 3) {

                user.getCart().show();

            } 
            else if (choice == 4) {

                OrderProcessor op = new OrderProcessor(user, user.getCart(), new Payment());
                op.start();

                try {
                    op.join();
                } catch (Exception e) {
                    System.out.println("Error processing order");
                }

            } 
            else if (choice == 5) {

                System.out.println("Thank you!");
                break;

            } 
            else {

                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}