package org.example.comparators;
import org.example.Product;
import java.util.Comparator;

public class ProductComparator implements Comparator<Product> {
    @Override
    public int compare(Product p1, Product p2){
        int nameCompare = p1.getName().compareTo(p2.getName());
        if(nameCompare != 0){
            return nameCompare;

        }
        return p1.getSpecification().compareTo(p2.getSpecification());

    }
    //-1 при p1 идет ранье, 0 равны, +1 p1 идет позже


}
