package ComparatorTests;

import Comparators.ComparatorDemo;
import Comparators.ProductComparator;
import org.example.*;
import org.example.Package;
import org.junit.Test;

import static org.junit.Assert.*;

public class ComparatorDemoTests {
    @Test
    public void test_1() {
        org.example.Package p1 = new org.example.Package("Картонная коробка", 1.0);

        PackagePieceProduct pp1 = new PackagePieceProduct(p1, "Книжки", "Мат анализ", 1.5, 5);
        PackagePieceProduct pp2 = new PackagePieceProduct(p1, "Книжки", "Алгеом", 1.5, 5);
        PackagePieceProduct pp3 = new PackagePieceProduct(p1, "Книжки", "Графы", 1.5, 5);

        PackagePieceProduct[] items1 = {pp1, pp2, pp3};
        PackagePieceProduct[] items2 = {pp2, pp3, pp1};

        ProductComparator comp = new ProductComparator();
        ComparatorDemo.sortGoods(items1, comp);

        assertArrayEquals(items1,items2);
    }

    @Test
    public void test_2() {
        Product p1 = new Product("Книжка", "Мат анализ");
        Product p2 = new Product("Книжка", "Алгеом");
        Product p3 = new Product("Елка", "К новому году");

        Product[] items1 = {p1, p2, p3};
        Product[] items2 = {p3, p2, p1};

        ProductComparator comp = new ProductComparator();
        ComparatorDemo.sortGoods(items1, comp);

        assertArrayEquals(items1,items2);
    }

    @Test
    public void test_3() {
        Product[] items = {};

        ProductComparator comp = new ProductComparator();
        ComparatorDemo.sortGoods(items, comp);

        assertEquals(0, items.length);
    }

    @Test(expected = IllegalArgumentException.class)
    public void test_4() {
        ProductComparator comp = new ProductComparator();
        ComparatorDemo.sortGoods(null, comp);
    }

    @Test(expected = IllegalArgumentException.class)
    public void test_5() {
        Product[] items = {new Product("name", "desc")};
        ComparatorDemo.sortGoods(items, null);
    }

    @Test
    public void test_6() {
        org.example.Package p1 = new Package("Картонная коробка", 1.0);
        PackageWeightedProduct[] items = {new PackageWeightedProduct(p1, "Чай", "Зеленый", 5)};

        ComparatorDemo.sortGoods(items, new ProductComparator());
        assertEquals("Чай", items[0].getName());
    }
}
