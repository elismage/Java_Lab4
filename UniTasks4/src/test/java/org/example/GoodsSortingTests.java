package org.example;

import org.example.comparators.ComparatorDemo;
import org.example.comparators.ProductComparator;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

class GoodsSortingTest {

    @Test
    void testSortBaseProducts() {
        Product p1 = new Product("Яблоко", "Зеленое");
        Product p2 = new Product("Банан", "Спелый");
        Product p3 = new Product("Яблоко", "Красное");

        Product[] goods = {p1, p2, p3};
        ComparatorDemo.sortGoods(goods, new ProductComparator());

        assertArrayEquals(new Product[]{p2, p1, p3}, goods);
    }

    @Test
    void testSortWeightProductsWithBaseComparator() {
        // Используем твой WeightProduct из 3-й лабы
        WeightProduct wp1 = new WeightProduct("Сахар", "Рафинад");
        WeightProduct wp2 = new WeightProduct("Мука", "Высший сорт");
        WeightProduct wp3 = new WeightProduct("Сахар", "Белый песок");

        WeightProduct[] goods = {wp1, wp2, wp3};
        Comparator<Product> baseComparator = new ProductComparator();

        ComparatorDemo.sortGoods(goods, baseComparator);

        assertArrayEquals(new WeightProduct[]{wp2, wp3, wp1}, goods);
    }
}