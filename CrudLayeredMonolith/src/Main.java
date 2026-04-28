import repository.InMemoryProductRepository;
import repository.ProductRepository;
import service.ProductService;
import view.ProductView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        ProductRepository repository = new InMemoryProductRepository();

        ProductService service = new ProductService(repository);

        SwingUtilities.invokeLater(() -> {

            ProductView view = new ProductView(service);
            view.setVisible(true);
        });
    }
}