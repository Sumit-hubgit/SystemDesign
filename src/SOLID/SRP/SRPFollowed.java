package SOLID.SRP;

import java.util.ArrayList;
import java.util.List;

public class SRPFollowed {
    public static void main(String[] args) {

    }
}

class Product1{
    String name;
    double price;

    Product1(String name, double price){
        this.name = name;
        this.price = price;
    }
}

class ShoppingCart1{
    List<Product1>products = new ArrayList<>();

    public void addItem(Product1 product){
        products.add(product);
        System.out.println("Item added in the list: "+ product.name);
    }
    public double calc(){
        double sum = 0;
        for(int i=0;i<products.size();i++){
            sum=sum+ products.get(i).price;
        }
//        for(Product product: products){
//            sum+= product.price;
//        }
        return sum;
    }
}
