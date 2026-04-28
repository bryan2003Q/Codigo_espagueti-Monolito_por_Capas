package view;

import model.Product;
import service.ProductService;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ProductView extends JFrame {
    private final ProductService service;

    private JTextField txtName, txtPrice, txtStock, txtCategory;
    private DefaultListModel<String> listModel;
    private JList<String> productList;
    private int selectedId = -1;

    public ProductView(ProductService service) {
        this.service = service;

        setTitle("Product CRUD - Layered Monolith");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        loadData();
    }

    private void initComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        add(mainPanel);

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                new TitledBorder("Product Details"),
                new EmptyBorder(10, 10, 10, 10)));

        txtName = new JTextField();
        txtPrice = new JTextField();
        txtStock = new JTextField();
        txtCategory = new JTextField();

        formPanel.add(new JLabel("Name:"));
        formPanel.add(txtName);
        formPanel.add(new JLabel("Price ($):"));
        formPanel.add(txtPrice);
        formPanel.add(new JLabel("Stock:"));
        formPanel.add(txtStock);
        formPanel.add(new JLabel("Category:"));
        formPanel.add(txtCategory);

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");

        buttonsPanel.add(btnAdd);
        buttonsPanel.add(btnUpdate);
        buttonsPanel.add(btnDelete);

        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonsPanel, BorderLayout.SOUTH);

        listModel = new DefaultListModel<>();
        productList = new JList<>(listModel);
        JScrollPane scroll = new JScrollPane(productList);
        scroll.setBorder(BorderFactory.createTitledBorder("Product List"));

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scroll, BorderLayout.CENTER);

        btnAdd.addActionListener(e -> {
            try {
                service.registerProduct(
                        txtName.getText(),
                        txtPrice.getText(),
                        txtStock.getText(),
                        txtCategory.getText());
                loadData();
                clearFields();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        btnUpdate.addActionListener(e -> {
            if (selectedId != -1) {
                try {
                    service.updateProduct(
                            selectedId,
                            txtName.getText(),
                            txtPrice.getText(),
                            txtStock.getText(),
                            txtCategory.getText());
                    loadData();
                    clearFields();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }
        });

        btnDelete.addActionListener(e -> {
            if (selectedId != -1) {
                service.deleteProduct(selectedId);
                loadData();
                clearFields();
            }
        });

        productList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int index = productList.getSelectedIndex();
                if (index >= 0) {
                    Product p = service.getAllProducts().get(index);
                    selectedId = p.getId();
                    txtName.setText(p.getName());
                    txtPrice.setText(String.valueOf(p.getPrice()));
                    txtStock.setText(String.valueOf(p.getStock()));
                    txtCategory.setText(p.getCategory());
                }
            }
        });
    }

    private void loadData() {
        listModel.clear();
        List<Product> products = service.getAllProducts();
        for (Product p : products) {
            listModel.addElement(p.toString());
        }
    }

    private void clearFields() {
        txtName.setText("");
        txtPrice.setText("");
        txtStock.setText("");
        txtCategory.setText("");
        selectedId = -1;
    }
}
