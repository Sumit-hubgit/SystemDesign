package SOLID.SRP;

import java.util.ArrayList;
import java.util.List;

public class Product {
    String name;
    double price;

    private Product(String name,double price){
        this.name=name;
        this.price=price;
    }

    public static void main(String[] args) {
        Product car = new Product("BMW",12);
        Product bike = new Product("Ducati",10);

        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.addItem(car);
        shoppingCart.addItem(bike);

    }
}

class ShoppingCart{
    ShoppingCart(){
        products = new ArrayList<>();
    }
    List<Product>products;


    public void addItem(Product product){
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
