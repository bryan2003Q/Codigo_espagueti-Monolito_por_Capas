import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CrudSpaghetti extends JFrame {

    ArrayList<String[]> products = new ArrayList<>();
    int idCounter = 1;

    JTextField txtName, txtPrice, txtStock, txtCategory;
    DefaultListModel<String> listModel;
    JList<String> productList;

    public CrudSpaghetti() {
        setTitle("CRUD Productos - Spaghetti PRO");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main container with padding
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        add(mainPanel);

        // --- TOP SECTION: FORM AND BUTTONS ---
        JPanel topPanel = new JPanel(new BorderLayout(10, 10));

        // Organized Form with Titled Border
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                new TitledBorder("Detalles del producto"),
                new EmptyBorder(10, 10, 10, 10)));

        txtName = new JTextField();
        txtPrice = new JTextField();
        txtStock = new JTextField();
        txtCategory = new JTextField();

        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(txtName);

        formPanel.add(new JLabel("Precio ($):"));
        formPanel.add(txtPrice);

        formPanel.add(new JLabel("Stock:"));
        formPanel.add(txtStock);

        formPanel.add(new JLabel("Categoría:"));
        formPanel.add(txtCategory);

        // Buttons Panel
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));

        JButton btnAdd = new JButton("Agregar");
        JButton btnUpdate = new JButton("Actualizar");
        JButton btnDelete = new JButton("Eliminar");

        buttonsPanel.add(btnAdd);
        buttonsPanel.add(btnUpdate);
        buttonsPanel.add(btnDelete);

        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonsPanel, BorderLayout.SOUTH);

        // --- BOTTOM SECTION: LIST ---
        listModel = new DefaultListModel<>();
        productList = new JList<>(listModel);
        JScrollPane scroll = new JScrollPane(productList);
        scroll.setBorder(BorderFactory.createTitledBorder("Lista de productos"));

        // Assemble everything in the main panel
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(scroll, BorderLayout.CENTER);

        // CREATE
        btnAdd.addActionListener(e -> {
            String id = String.valueOf(idCounter++);
            String name = txtName.getText();
            String price = txtPrice.getText();
            String stock = txtStock.getText();
            String category = txtCategory.getText();

            products.add(new String[] { id, name, price, stock, category });

            listModel.addElement(
                    "ID: " + id +
                            " | " + name +
                            " | $" + price +
                            " | Stock: " + stock +
                            " | " + category);

            clearFields();
        });

        // UPDATE
        btnUpdate.addActionListener(e -> {
            int index = productList.getSelectedIndex();
            if (index >= 0) {

                String id = products.get(index)[0];

                products.set(index, new String[] {
                        id,
                        txtName.getText(),
                        txtPrice.getText(),
                        txtStock.getText(),
                        txtCategory.getText()
                });

                listModel.set(index,
                        "ID: " + id +
                                " | " + txtName.getText() +
                                " | $" + txtPrice.getText() +
                                " | Stock: " + txtStock.getText() +
                                " | " + txtCategory.getText());

                clearFields();
            }
        });

        // DELETE
        btnDelete.addActionListener(e -> {
            int index = productList.getSelectedIndex();
            if (index >= 0) {
                products.remove(index);
                listModel.remove(index);
                clearFields();
            }
        });

        // READ (SELECT)
        productList.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int index = productList.getSelectedIndex();
                if (index >= 0) {
                    txtName.setText(products.get(index)[1]);
                    txtPrice.setText(products.get(index)[2]);
                    txtStock.setText(products.get(index)[3]);
                    txtCategory.setText(products.get(index)[4]);
                }
            }
        });
    }

    private void clearFields() {
        txtName.setText("");
        txtPrice.setText("");
        txtStock.setText("");
        txtCategory.setText("");
    }

    public static void main(String[] args) {
        new CrudSpaghetti().setVisible(true);
    }
}