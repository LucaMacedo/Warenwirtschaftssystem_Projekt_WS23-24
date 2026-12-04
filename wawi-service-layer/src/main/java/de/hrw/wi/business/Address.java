package de.hrw.wi.business;

public class Address {

    private String addressId;
    private String street;
    private String streetnumber;
    private String postalCode;
    private String city;
    private String country;
    private String affix;

    public Address(String addressId,
                   String street,
                   String streetnumber,
                   String postalCode,
                   String city,
                   String country,
                   String affix
    ) {
        super();
        
        if (addressId != null) {
            this.addressId = addressId;
        } else {
            this.addressId = "";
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
        
    }

    public String getAddressId() {
        return this.addressId;
    }
    
    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getStreetnumber() {
        return streetnumber;
    }

    public void setStreetnumber(String streetnumber) {
        this.streetnumber = streetnumber;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getAffix() {
        return affix;
    }

    public void setAffix(String affix) {
        this.affix = affix;
    }

}
