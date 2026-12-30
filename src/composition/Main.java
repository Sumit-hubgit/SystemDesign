package composition;

public class Main {
    public static void main(String[] args) {

        Product laptop = new Product("1","laptop",5);
        Product mobile = new Product("2","mobile",1);

        Product car = new Product("3","car",5);
        Product bike = new Product("4","bike",100);

        Order order1 = new Order(1);
        order1.addItems(laptop,2);
        order1.addItems(mobile,1);

        Order order2 = new Order(2);
        order2.addItems(car,1);
        order2.addItems(bike,1);

        System.out.println(order1.status);
        System.out.println(order1.invoice());
        order1.ship();
        System.out.println(order1.status);

    }
}
