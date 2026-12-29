package temp.movie;

public class Booking {
    int id;
    BookingStatus status;
    int totalAmount;
    Customer customer;
    Show show;

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        this.show = show;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(int totalAmount) {
        this.totalAmount = totalAmount;
    }

    Booking(int id, BookingStatus status, int totalAmount, Customer customer, Show show){
        this.id=id;
        this.totalAmount=totalAmount;
        this.customer=customer;
        this.status  = status;
        this.show=show;
    }
}
