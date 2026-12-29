package temp.movie;

public class Customer {
    private  String customerName;
    private  String customerId;
    private  String emailId;

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    Customer(String name, String customerId, String emailId){
        this.customerName = name;
        this.customerId=customerId;
        this.emailId = emailId;
    }


}
