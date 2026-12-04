package de.hrw.wi.business;

public class Contact {

    private String customerEMail;
    private String customerPhone;

    public Contact(String customerEMail, String customerPhone) {
        
        super();
        
        if (customerEMail != null) {
            this.customerEMail = customerEMail;
        } else {
            this.customerEMail = "";
        }
        
        if (customerPhone != null) {
            this.customerPhone = customerPhone;
        } else {
            this.customerPhone = "";
        }
        
    }

    public String getCustomerEMail() {
        return customerEMail;
    }

    public void setCustomerEMail(String customerEMail) {
        this.customerEMail = customerEMail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

}
