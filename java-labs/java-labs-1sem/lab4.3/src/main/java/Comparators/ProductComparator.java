package Comparators;

import org.example.Product;
import java.util.Comparator;

public class ProductComparator implements Comparator<Product> {
    @Override
    public int compare(Product p1, Product p2) {
        int nameComp = p1.getName().compareTo(p2.getName());
        if (nameComp != 0) {
            return nameComp;
        }
        return p1.getDescription().compareTo(p2.getDescription());
    }
}
