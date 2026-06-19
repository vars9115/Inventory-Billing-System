import java.util.ArrayList;
import java.util.Scanner;

class Item {
    String name;
    double price;
    int stock;

    Item(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
}

public class InventoryBilling {

    static ArrayList<Item> items = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add item
    static void addItem() {
        System.out.print("Enter Item Name: ");
        String name = sc.next();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        System.out.print("Enter Stock: ");
        int stock = sc.nextInt();

        items.add(new Item(name, price, stock));
        System.out.println("Item Added Successfully!\n");
    }

    // View items
    static void viewItems() {
        System.out.println("\n--- INVENTORY LIST ---");

        if (items.isEmpty()) {
            System.out.println("No items available");
            return;
        }

        for (Item i : items) {
            System.out.println("Name: " + i.name +
                    " | Price: " + i.price +
                    " | Stock: " + i.stock);
        }
    }

    // Update stock
    static void updateStock() {
        System.out.print("Enter item name: ");
        String name = sc.next();

        for (Item i : items) {
            if (i.name.equalsIgnoreCase(name)) {
                System.out.print("Enter new stock: ");
                i.stock = sc.nextInt();
                System.out.println("Stock Updated!");
                return;
            }
        }
        System.out.println("Item not found!");
    }

    // Generate bill
    static void generateBill() {
        double total = 0;

        while (true) {
            System.out.print("Enter item name (or 'done'): ");
            String name = sc.next();

            if (name.equalsIgnoreCase("done")) {
                break;
            }

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            for (Item i : items) {
                if (i.name.equalsIgnoreCase(name)) {
                    if (i.stock >= qty) {
                        i.stock -= qty;
                        total += i.price * qty;
                    } else {
                        System.out.println("Insufficient stock for " + name);
                    }
                }
            }
        }

        System.out.println("\n-------------------");
        System.out.println("TOTAL BILL: " + total);
        System.out.println("-------------------\n");
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== INVENTORY MENU =====");
            System.out.println("1. Add Item");
            System.out.println("2. View Items");
            System.out.println("3. Update Stock");
            System.out.println("4. Generate Bill");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    viewItems();
                    break;
                case 3:
                    updateStock();
                    break;
                case 4:
                    generateBill();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}