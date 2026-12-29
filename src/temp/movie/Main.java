package temp.movie;

public class Main {
    public static void main(String[] args) {

        Customer alice = new Customer("Alice","1","alice@gmail.com");
        Customer bob  = new Customer("Bob","2","bob@gmail.com");

        Show show1 = new Show("Dune","123","9");
        Show show2 = new Show("Avengers","123","12");

        Booking booking1 = new Booking(1,BookingStatus.CONFIRMED,1000,alice,show1);

        printBooking(booking1);
    }

    public static void  printBooking(Booking booking){
        Customer customer = booking.getCustomer();
        Show show = booking.getShow();

        System.out.println("Customer Info: ");
        System.out.println("Name: " + customer.getCustomerName());
        System.out.println("email: " + customer.getEmailId());

        System.out.println("Show Info: ");
        System.out.println("Name: "+ show.getMovieName());
        System.out.println("Time: " + show.getStartTime());
    }
}
