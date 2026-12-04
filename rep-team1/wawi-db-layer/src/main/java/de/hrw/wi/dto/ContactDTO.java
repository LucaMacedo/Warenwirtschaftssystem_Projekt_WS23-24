package de.hrw.wi.dto;

public class ContactDTO {

    private String customerEMail;
    private String customerPhone;

    public ContactDTO(String customerEMail, String customerPhone) {
        super();
        this.customerEMail = customerEMail;
        this.customerPhone = customerPhone;
    }
//
//    public ContactDTO(String customerEMail, String customerPhone) {
//        
//        super();
//        
//        if (customerEMail != null) {
//            this.customerEMail = customerEMail;
//        } else {
//            this.customerEMail = "";
//        }
//        
//        if (customerPhone != null) {
//            this.customerPhone = customerPhone;
//        } else {
//            this.customerPhone = "";
//        }
//        
//    }

    public ContactDTO() {
        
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
