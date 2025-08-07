package dev.abhisek.server.config;

import dev.abhisek.server.entity.Product;
import dev.abhisek.server.entity.Category;
import dev.abhisek.server.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class ProductDataLoader implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            loadSampleProducts();
            System.out.println("Sample products loaded successfully!");
        } else {
            System.out.println("Products already exist, skipping data loading.");
        }
    }

    private void loadSampleProducts() {
        // Electronics Products
        Product product1 = new Product();
        product1.setId("001");
        product1.setName("iPhone 15 Pro");
        product1.setPrice(999);
        product1.setCategory(Category.ELECTRONICS);
        product1.setImgUrl("https://store.storeimages.cdn-apple.com/4982/as-images.apple.com/is/iphone-15-pro-finish-select-202309-6-1inch-naturaltitanium");
        product1.setQuantity(10);

        Product product2 = new Product();
        product2.setId("002");
        product2.setName("Samsung Galaxy S24");
        product2.setPrice(899);
        product2.setCategory(Category.ELECTRONICS);
        product2.setImgUrl("https://images.samsung.com/is/image/samsung/p6pim/in/2401/gallery/in-galaxy-s24-s921-sm-s921bzvcins-539187803");
        product2.setQuantity(15);

        Product product3 = new Product();
        product3.setId("003");
        product3.setName("MacBook Pro M3");
        product3.setPrice(1999);
        product3.setCategory(Category.ELECTRONICS);
        product3.setImgUrl("https://store.storeimages.cdn-apple.com/4982/as-images.apple.com/is/mbp14-spacegray-select-202310");
        product3.setQuantity(5);

        // Save all products in batch
        productRepository.saveAll(Arrays.asList(
                product1, product2, product3
        ));
    }
}
