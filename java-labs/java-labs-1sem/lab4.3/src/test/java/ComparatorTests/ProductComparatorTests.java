package ComparatorTests;

import Comparators.ProductComparator;
import org.example.*;
import org.example.Package;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProductComparatorTests {
    @Test
    public void test_1() {
        Product p1 = new Product("Ноутбук", "lenovo");
        Product p2 = new Product("Ноутбук", "lenovo");

        ProductComparator comp = new ProductComparator();
        assertEquals(0, comp.compare(p1, p2));
    }

    @Test
    public void test_2() {
        Product p1 = new Product("Ноутбук", "lenovo");
        Product p2 = new Product("Ноутбук", "honor");

        ProductComparator comp = new ProductComparator();
        assertTrue(comp.compare(p1, p2) != 0);
    }

    @Test
    public void test_3() {
        Package p1 = new Package("Картонная коробка", 1.0);
        Package p2 = new Package("Металлический сейф", 250.0);

        PackageWeightedProduct pw1 = new PackageWeightedProduct(p1, "Книжки", "Мат анализ", 4.0);
        PackagePieceProduct pp1 = new PackagePieceProduct(p2, "Книжки", "Мат анализ", 1.5, 5);
        PackagePieceProduct pp2 = new PackagePieceProduct(p2, "Книжки", "Алгеом", 1.5, 5);

        ProductComparator comp = new ProductComparator();
        assertEquals(0, comp.compare(pw1, pp1));
        assertTrue(comp.compare(pp1, pp2) != 0);
    }
}
