package org.example.comparators;
import org.example.Product;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

public class ComparatorDemo {
    public static <T extends Product> void sortGoods(T[] goods, Comparator<? super T> comparator){
        Objects.requireNonNull(goods,"Goods must not be null.");
        Objects.requireNonNull(comparator, "Comparator must not be null.");
        Arrays.sort(goods, comparator);
    }
}
