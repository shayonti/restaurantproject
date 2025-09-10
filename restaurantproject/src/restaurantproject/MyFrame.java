package restaurantproject;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MyFrame extends JFrame {
    public MyFrame(String title) {
        super(title);

        
        setLayout(new GridLayout(0, 1, 5, 5)); 

        JLabel lblTitle = new JLabel("🍔 Restaurant Management GUI", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTitle);

        JButton btnAdd = new JButton("1️⃣ Add Menu Item ");
        JButton btnUpdate = new JButton("2️⃣ Update Menu Item Price ");
        JButton btnDelete = new JButton("3️⃣ Delete Menu Item ");
        JButton btnPlaceOrder = new JButton("4️⃣ Place Order ");
        JButton btnShow = new JButton("5️⃣ Show All Orders ");
        JButton btnSearch = new JButton("6️⃣ Search Order by ID (Memory)");
        JButton btnExit = new JButton("0️⃣ Exit");

      
        add(btnAdd);
        add(btnUpdate);
        add(btnDelete);
        add(btnPlaceOrder);
        add(btnShow);
        add(btnSearch);
        add(btnExit);

        
        btnAdd.addActionListener(e -> {
            JTextField idField = new JTextField();
            JTextField nameField = new JTextField();
            JTextField priceField = new JTextField();

            Object[] inputFields = {
                    "ID:", idField,
                    "Name:", nameField,
                    "Price:", priceField
            };

            int option = JOptionPane.showConfirmDialog(
                    null, inputFields,
                    "Add Menu Item",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (option == JOptionPane.OK_OPTION) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    String name = nameField.getText();
                    double price = Double.parseDouble(priceField.getText());

                    MenuItem item = new MenuItem(id, name, price);
                    DatabaseUtil.insertMenuItem(item);

                    JOptionPane.showMessageDialog(null, "Item added: " + name);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, " Invalid input!");
                }
            }
        });

      
        btnUpdate.addActionListener(e -> {
            JTextField idField = new JTextField();
            JTextField priceField = new JTextField();

            Object[] inputFields = {
                    "ID:", idField,
                    "New Price:", priceField
            };

            int option = JOptionPane.showConfirmDialog(
                    null, inputFields,
                    "Update Price",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (option == JOptionPane.OK_OPTION) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    double price = Double.parseDouble(priceField.getText());

                    DatabaseUtil.updateMenuItemPrice(id, price);

                    JOptionPane.showMessageDialog(null, " Price updated for Item ID " + id);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, " Failed to update!");
                    ex.printStackTrace();
                }
            }
        });

      
        btnDelete.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Enter Menu Item ID to delete:");
            try {
                int id = Integer.parseInt(idStr);
                DatabaseUtil.deleteMenuItem(id);
                JOptionPane.showMessageDialog(null, "Item deleted (ID: " + id + ")");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, " Failed to delete!");
            }
        });

     
        btnPlaceOrder.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Enter Menu Item ID to order:");
            try {
                int id = Integer.parseInt(idStr);
                DatabaseUtil.insertOrder(new Order(id, "Sample Order", 100.0, 1)); 
                JOptionPane.showMessageDialog(null, " Order placed for Item ID " + id);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Failed to place order!");
            }
        });

   
        btnShow.addActionListener(e -> {
            try {
                List<MenuItem> items = DatabaseUtil.getAllMenuItems(); 

                String[] columnNames = {"ID", "Name", "Price"};
                Object[][] data = new Object[items.size()][3];

                for (int i = 0; i < items.size(); i++) {
                    data[i][0] = items.get(i).getId();
                    data[i][1] = items.get(i).getName();
                    data[i][2] = items.get(i).getPrice();
                }

                JTable table = new JTable(data, columnNames);
                JScrollPane scrollPane = new JScrollPane(table);

                JOptionPane.showMessageDialog(null, scrollPane, "Menu Items", JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Failed to fetch data!");
            }
        });

      
        btnSearch.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Enter Order ID:");
            try {
                int id = Integer.parseInt(idStr);
                DatabaseUtil.searchOrderById(id);
                JOptionPane.showMessageDialog(null, " Check console for result!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, " Invalid ID!");
            }
        });

        
        btnExit.addActionListener(e -> System.exit(0));

        
        setSize(450, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}