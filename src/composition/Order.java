package composition;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {
    private int orderId;
    Status status;
    private long totalAmount;

    List<OrderItem>orderItems;

    Order(int orderId){
        this.orderId=orderId;
        this.status=Status.CREATED;
        this.orderItems = new ArrayList<>();
    }

    public void addItems(Product product,int quantity){

        OrderItem item = new OrderItem(product.getProductId(),quantity,product.getPrice());
        orderItems.add(item);
        totalAmount+=item.getLineTotal();
    }

    public long invoice(){
        return  totalAmount;
    }

    public void ship(){
        status=Status.SHIPPED;
    }
}
