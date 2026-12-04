package de.hrw.wi.dto;

public class AddressDTO {

    private String addressID;
    private String street;
    private String streetnumber;
    private String postalCode;
    private String city;
    private String country;
    private String affix;
    private String active;

    public AddressDTO(String addressID, String street, String streetnumber, String postalCode,
            String city, String country, String affix) {

        super();

        if (addressID != null) {
            this.addressID = addressID;
        } else {
            this.addressID = "";
        }

        if (street != null) {
            this.street = street;
        } else {
            this.street = "";
        }

        if (streetnumber != null) {
            this.streetnumber = streetnumber;
        } else {
            this.streetnumber = "";
        }

        if (postalCode != null) {
            this.postalCode = postalCode;
        } else {
            this.postalCode = "";
        }

        if (city != null) {
            this.city = city;
        } else {
            this.city = "";
        }

        if (country != null) {
            this.country = country;
        } else {
            this.country = "";
        }

        if (affix != null) {
            this.affix = affix;
        } else {
            this.affix = "";
        }

        this.active = "true";

    }

    public AddressDTO() {
        // TODO Auto-generated constructor stub
    }



    public String getAddressID() {
        return this.addressID;
    }

    public String getStreet() {
        return this.street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getStreetnumber() {
        return this.streetnumber;
    }

    public void setStreetnumber(String streetnumber) {
        this.streetnumber = streetnumber;
    }

    public String getPostalCode() {
        return this.postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCity() {
        return this.city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return this.country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getAffix() {
        return this.affix;
    }

    public void setAffix(String affix) {
        this.affix = affix;
    }

    public String getActive() {
        return this.active;
    }

    public void setActive(String active) {
        this.active = active;
    }

}
