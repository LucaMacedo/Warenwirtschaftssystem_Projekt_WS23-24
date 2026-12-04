package de.hrw.wi.dto;

public class CustomerDTO {

    private String customerID;
    private String customerPrename;
    private String customerLastname;
    private String gender;
    private String customerBirthday;
    private AddressDTO adresse;
    private ContactDTO contact;
    private String active;

    public CustomerDTO() {
        super();
    }

    public CustomerDTO(String customerID, String customerPrename, String customerLastname,
            String gender, String customerBirthday, AddressDTO adresse, ContactDTO contact) {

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
            this.adresse = new AddressDTO("", "", "", "", "", "", "");
        }

        if (contact != null) {
            this.contact = contact;
        } else {
            this.contact = new ContactDTO("", "");
        }

        active = "true";

    }

    public String getCustomerID() {
        return this.customerID;
    }

    public String getCustomerPrename() {
        return this.customerPrename;
    }

    public void setCustomerPrename(String customerPrename) {
        this.customerPrename = customerPrename;
    }

    public String getCustomerLastname() {
        return this.customerLastname;
    }

    public void setCustomerLastname(String customerLastname) {
        this.customerLastname = customerLastname;
    }

    public String getGender() {
        return this.gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCustomerBirthday() {
        return this.customerBirthday;
    }

    public void setCustomerBirthday(String customerBirthday) {
        this.customerBirthday = customerBirthday;
    }

    public AddressDTO getAdresse() {
        return this.adresse;
    }

    public void setAdresse(AddressDTO adresse) {
        this.adresse = adresse;
    }

    public ContactDTO getContact() {
        return this.contact;
    }

    public void setContact(ContactDTO contact) {
        this.contact = contact;
    }

    public String getActive() {
        return active;
    }

    public void setActive(String active) {
        this.active = active;
    }

}
