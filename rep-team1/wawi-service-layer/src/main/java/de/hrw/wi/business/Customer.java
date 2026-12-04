package de.hrw.wi.business;

import de.hrw.wi.dto.AddressDTO;
import de.hrw.wi.dto.ContactDTO;
import de.hrw.wi.dto.CustomerDTO;

public class Customer {

    private String customerID;
    private String customerPrename;
    private String customerLastname;
    private String gender;
    private String customerBirthday;
    private Address adresse;
    private Contact contact;

    public Customer() {
        super();
    }

    public Customer(String customerID) {
        super();

        if (customerID != null) {
            this.customerID = customerID;
        } else {
            this.customerID = "";
        }
        this.customerPrename = "";
        this.customerLastname = "";
        this.gender = "";
        this.customerBirthday = "";
        this.adresse = new Address("", "", "", "", "", "", "");
        this.contact = new Contact("", "");
    }

    public Customer(String customerID, String customerPrename, String customerLastname,
            String gender, String customerBirthday, Address adresse, Contact contact) {
        super();

        if (customerID != null) {
            this.customerID = customerID;
        } else {
            this.customerID = "";
        }

        if (customerPrename != null) {
            this.customerPrename = customerPrename;
        } else {
            this.customerPrename = "";
        }

        if (customerLastname != null) {
            this.customerLastname = customerLastname;
        } else {
            this.customerLastname = "";
        }

        if (gender != null) {
            this.gender = gender;
        } else {
            this.gender = "";
        }

        if (customerBirthday != null) {
            this.customerBirthday = customerBirthday;
        } else {
            this.customerBirthday = "";
        }

        if (adresse != null) {
            this.adresse = adresse;
        } else {
            this.adresse = new Address("", "", "", "", "", "", "");
        }

        if (contact != null) {
            this.contact = contact;
        } else {
            this.contact = new Contact("", "");
        }

    }

    public String getCustomerID() {
        return customerID;
    }

    public String getCustomerPrename() {
        return customerPrename;
    }

    public void setCustomerPrename(String customerPrename) {
        this.customerPrename = customerPrename;
    }

    public String getCustomerLastname() {
        return customerLastname;
    }

    public void setCustomerLastname(String customerLastname) {
        this.customerLastname = customerLastname;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCustomerBirthday() {
        return customerBirthday;
    }

    public void setCustomerBirthday(String customerBirthday) {
        this.customerBirthday = customerBirthday;
    }

    public Address getAdresse() {
        return adresse;
    }

    public void setAdresse(Address adresse) {
        this.adresse = adresse;
    }

    public Contact getContact() {
        return contact;
    }

    public void setContact(Contact contact) {
        this.contact = contact;
    }

    public CustomerDTO generateDTO() {
        return new CustomerDTO(this.customerID, this.customerPrename, this.customerLastname,
                this.gender, this.customerBirthday,
                new AddressDTO(this.adresse.getAddressId(), this.adresse.getStreet(),
                        this.adresse.getStreetnumber(), this.adresse.getPostalCode(),
                        this.adresse.getCity(), this.adresse.getCountry(), this.adresse.getAffix()),
                new ContactDTO(this.contact.getCustomerEMail(), this.contact.getCustomerPhone()));
    }

}
