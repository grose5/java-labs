package Comparators;

import org.example.Product;

import java.util.Arrays;
import java.util.Comparator;

public class ComparatorDemo {
    public static <T extends Product> void sortGoods(T[] goods, Comparator<? super T> comp){
        if(goods == null){
            throw new IllegalArgumentException("goods не должен быть null");
        }
        if(comp == null){
            throw new IllegalArgumentException("comp не должен быть null");
        }

        Arrays.sort(goods, comp);
    }
}
