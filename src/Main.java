
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {

    InventoryManager manager = new InventoryManager();

    JTextField idField, nameField, categoryField;
    JTextField priceField, quantityField, supplierField;

    JTable table;
    DefaultTableModel model;

    JLabel totalLabel, lowStockLabel;

    public Main() {

        setTitle("Inventory Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));


        JLabel heading = new JLabel(
                "INVENTORY MANAGEMENT SYSTEM",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(Color.WHITE);
        heading.setOpaque(true);
        heading.setBackground(new Color(35, 65, 100));
        heading.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        add(heading, BorderLayout.NORTH);


        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 15, 15)
        );


        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        formPanel.setBorder(
                BorderFactory.createTitledBorder("Product Details")
        );

        idField = new JTextField();
        nameField = new JTextField();
        categoryField = new JTextField();
        priceField = new JTextField();
        quantityField = new JTextField();
        supplierField = new JTextField();

        formPanel.add(new JLabel("Product ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Product Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Category:"));
        formPanel.add(categoryField);

        formPanel.add(new JLabel("Price:"));
        formPanel.add(priceField);

        formPanel.add(new JLabel("Quantity:"));
        formPanel.add(quantityField);

        formPanel.add(new JLabel("Supplier Name:"));
        formPanel.add(supplierField);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton addButton = new JButton("Add Product");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search");
        JButton showButton = new JButton("Show All");
        JButton clearButton = new JButton("Clear");


        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(showButton);
        buttonPanel.add(clearButton);


        String[] columns = {
                "Product ID", "Name", "Category",
                "Price", "Quantity", "Supplier"
        };

        model = new DefaultTableModel(columns, 0) {

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Product Records")
        );

        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));

        totalLabel = new JLabel("Total Products: 0");
        lowStockLabel = new JLabel("Low Stock: 0");

        totalLabel.setFont(new Font("Arial", Font.BOLD, 15));
        lowStockLabel.setFont(new Font("Arial", Font.BOLD, 15));
        lowStockLabel.setForeground(Color.RED);

        infoPanel.add(totalLabel);
        infoPanel.add(Box.createHorizontalStrut(40));
        infoPanel.add(lowStockLabel);


        JPanel upperPanel = new JPanel(new BorderLayout(10, 10));

        upperPanel.add(formPanel, BorderLayout.CENTER);
        upperPanel.add(buttonPanel, BorderLayout.SOUTH);

        mainPanel.add(upperPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(infoPanel, BorderLayout.SOUTH);

        add(mainPanel, BorderLayout.CENTER);


        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addProduct();
            }
        });


        updateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateProduct();
            }
        });


        deleteButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                deleteProduct();
            }
        });


        searchButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                searchProduct();
            }
        });


        showButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                refreshTable();
            }
        });


        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearFields();
            }
        });


        table.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e) {

                int row = table.getSelectedRow();

                if (row >= 0) {
                    idField.setText(model.getValueAt(row, 0).toString());
                    nameField.setText(model.getValueAt(row, 1).toString());
                    categoryField.setText(model.getValueAt(row, 2).toString());
                    priceField.setText(model.getValueAt(row, 3).toString());
                    quantityField.setText(model.getValueAt(row, 4).toString());
                    supplierField.setText(model.getValueAt(row, 5).toString());
                }
            }
        });

        refreshTable();

        setVisible(true);
    }


    private Product readProduct() {

        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String category = categoryField.getText().trim();
        String supplier = supplierField.getText().trim();

        if (id.isEmpty() || name.isEmpty() ||
                category.isEmpty() || priceField.getText().trim().isEmpty() ||
                quantityField.getText().trim().isEmpty() ||
                supplier.isEmpty()) {

            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return null;
        }

        try {

            double price = Double.parseDouble(priceField.getText());
            int quantity = Integer.parseInt(quantityField.getText());

            if (price < 0 || quantity < 0) {
                JOptionPane.showMessageDialog(
                        this, "Price and quantity cannot be negative!"
                );
                return null;
            }

            Product p = new Product(
                    id, name, category, price, quantity, supplier
            );

            return p;

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Enter valid price and quantity!"
            );

            return null;
        }
    }


    private void addProduct() {

        Product p = readProduct();

        if (p == null) {
            return;
        }

        if (manager.searchProduct(p.getId()) != null) {
            JOptionPane.showMessageDialog(
                    this, "Product ID already exists!"
            );
            return;
        }

        manager.addProduct(p);

        refreshTable();
        clearFields();

        JOptionPane.showMessageDialog(
                this, "Product Added Successfully!"
        );
    }


    private void updateProduct() {

        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Product ID!");
            return;
        }

        Product p = readProduct();

        if (p == null) {
            return;
        }

        boolean result = manager.updateProduct(id, p);

        if (result) {

            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(
                    this, "Product Updated Successfully!"
            );

        } else {

            JOptionPane.showMessageDialog(
                    this, "Product Not Found!"
            );
        }
    }


    private void deleteProduct() {

        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter Product ID!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this product?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            if (manager.deleteProduct(id)) {

                refreshTable();
                clearFields();

                JOptionPane.showMessageDialog(
                        this, "Product Deleted Successfully!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this, "Product Not Found!"
                );
            }
        }
    }


    private void searchProduct() {

        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this, "Enter Product ID to Search!"
            );
            return;
        }

        Product p = manager.searchProduct(id);

        if (p != null) {

            model.setRowCount(0);

            model.addRow(new Object[]{
                    p.getId(),
                    p.getName(),
                    p.getCategory(),
                    p.getPrice(),
                    p.getQuantity(),
                    p.getSupplier()
            });

        } else {

            JOptionPane.showMessageDialog(
                    this, "Product Not Found!"
            );
        }
    }


    private void refreshTable() {

        model.setRowCount(0);

        for (int i = 0; i < manager.getAllProducts().size(); i++) {

            Product p = manager.getAllProducts().get(i);

            model.addRow(new Object[]{
                    p.getId(),
                    p.getName(),
                    p.getCategory(),
                    p.getPrice(),
                    p.getQuantity(),
                    p.getSupplier()
            });
        }

        updateDashboard();
    }


    private void updateDashboard() {

        int total = manager.getAllProducts().size();
        int lowStock = 0;

        for (int i = 0; i < manager.getAllProducts().size(); i++) {

            Product p = manager.getAllProducts().get(i);

            if (p.getQuantity() <= 5) {
                lowStock++;
            }
        }

        totalLabel.setText("Total Products: " + total);
        lowStockLabel.setText("Low Stock: " + lowStock);
    }


    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        categoryField.setText("");
        priceField.setText("");
        quantityField.setText("");
        supplierField.setText("");

        table.clearSelection();
    }


    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            public void run() {
                new Main();
            }
        });
    }
}
