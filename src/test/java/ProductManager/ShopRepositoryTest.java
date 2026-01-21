package ProductManager;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ShopRepositoryTest {
    @Test
    public void removeWhenProductExist() {
        ShopRepository repo = new ShopRepository();
        Product product1 = new Product(1, "телевизор", 40_000);
        Product product2 = new Product(222, "Велосипед", 10_000);
        Product product3 = new Product(33, "Кровать", 15_000);

        repo.add(product1);
        repo.add(product2);
        repo.add(product3);
        repo.remove(222);

        Product[] actual = repo.findAll();
        Product[] expected = {product1, product3};

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void removeWhenProductNotExist() {
        ShopRepository repo = new ShopRepository();
        Product product1 = new Product(1, "телевизор", 40_000);
        Product product2 = new Product(222, "Велосипед", 10_000);
        Product product3 = new Product(33, "Кровать", 15_000);

        repo.add(product1);
        repo.add(product2);
        repo.add(product3);

        Assertions.assertThrows(NotFoundException.class, () -> repo.remove(4));
    }
}