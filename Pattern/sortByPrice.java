package Pattern;

import Entity.Product;

import java.util.List;

import static java.util.Arrays.compare;

public class sortByPrice implements sortPrice{

    @Override
    public void sort(List<Product> products) {
        products.sort((s1, s2) -> Double.compare(s1.getPrice() , s2.getPrice()) );
    }

}
