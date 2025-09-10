package restaurantproject;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Mode:");
        System.out.println("1. Console Menu");
        System.out.println("2. GUI (JFrame)");
        int mode = sc.nextInt();

        if (mode == 1) {
            runConsoleMenu();
        } else {
            javax.swing.SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    new MyFrame("Restaurant GUI").setVisible(true);
                }
            });
        }
    }

    
    public static void runConsoleMenu() {
        Scanner sc = new Scanner(System.in);

        Restaurant res = new Restaurant("Foodies", "Sylhet");
        res.showDetails();

        RestaurantService<Order> orderService = new RestaurantService<>();

        while (true) {
            try {
                System.out.println(" Restaurant Menu ---");
                System.out.println("1. Add Menu Item");
                System.out.println("2. Update Menu Item Price ");
                System.out.println("3. Delete Menu Item ");
                System.out.println("4. Place Order ");
                System.out.println("5. Show All Orders ");
                System.out.println("6. Search Order by ID ");
                System.out.println("0. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();

                if (choice == 1) { 
                    System.out.print("Enter id: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter price: ");
                    while (!sc.hasNextDouble()) {
                        System.out.println("Enter a valid price!");
                        sc.next();
                    }
                    double price = sc.nextDouble();

                    MenuItem item = new MenuItem(id, name, price);
                    DatabaseUtil.insertMenuItem(item);

                } else if (choice == 2) { 
                    System.out.print("Enter id: ");
                    int id = sc.nextInt();
                    System.out.print("Enter new price: ");
                    while (!sc.hasNextDouble()) {
                        System.out.println("Enter a valid price!");
                        sc.next();
                    }
                    double price = sc.nextDouble();

                    DatabaseUtil.updateMenuItemPrice(id, price);

                } else if (choice == 3) { 
                    System.out.print("Enter id to delete: ");
                    int id = sc.nextInt();
                    DatabaseUtil.deleteMenuItem(id);

                } else if (choice == 4) { 
                    System.out.print("Enter id: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter price: ");
                    while (!sc.hasNextDouble()) {
                        System.out.println("Enter a valid price!");
                        sc.next();
                    }
                    double price = sc.nextDouble();

                    System.out.print("Enter quantity: ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Enter a valid quantity!");
                        sc.next();
                    }
                    int qty = sc.nextInt();

                    Order order = new Order(id, name, price, qty);

                    
                    orderService.addItem(order);

                  
                    DatabaseUtil.insertOrder(order);

                } else if (choice == 5) { 
                    System.out.println(" Orders in Memory ");
                    orderService.showAll(); 

                    System.out.println(" Orders in Database ");
                    DatabaseUtil.showAllOrders(); 

                } else if (choice == 6) { 
                    System.out.print("Enter Order ID to search: ");
                    while (!sc.hasNextInt()) {
                        System.out.println("Enter a valid ID!");
                        sc.next();
                    }
                    int id = sc.nextInt();

                    System.out.println("Searching in Memory ");
                    orderService.searchById(id);

                    System.out.println(" Searching in Database ");
                    DatabaseUtil.searchOrderById(id);

                } else if (choice == 0) { 
                    System.out.println("Exiting...");
                    break;

                } else {
                    System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println(" Error occurred!");
                e.printStackTrace();
                sc.nextLine();
            } finally {
                System.out.println("Operation Completed.");
            }
        } 
    } 
}