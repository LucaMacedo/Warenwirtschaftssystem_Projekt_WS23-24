package de.hrw.wi.customerTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import de.hrw.wi.business.Address;

public class AddressTest {

    private static final String STREET = "Irgenwo Straße";
    private static final String AFFIX = "Kein Adresszusatz";
    private static final String STREETNUMBER = "2";
    private static final String CITY = "Biberach";
    private static final String COUNTRY = "Deutschland";
    private static final String POSTALCODE = "86454";

    Address address = new Address(
            "08062023001",
            "Paparazzi Straße",
            "12",
            "",
            "Bregenz",
            "Österreich",
            "65412");

    @Test
    void streetTest() {
        address.setStreet(STREET);
        assertEquals(STREET, address.getStreet());
    }

    @Test
    void affixTest() {
        address.setAffix(AFFIX);
        assertEquals(AFFIX, address.getAffix());
    }

    @Test
    void streetnumberTest() {
        address.setStreetnumber(STREETNUMBER);
        assertEquals(STREETNUMBER, address.getStreetnumber());
    }

    @Test
    void cityTest() {
        address.setCity(CITY);
        assertEquals(CITY, address.getCity());
    }

    @Test
    void countryTest() {
        address.setCountry(COUNTRY);
        assertEquals(COUNTRY, address.getCountry());
    }

    @Test
    void postalCodeTest() {
        address.setPostalCode(POSTALCODE);
        assertEquals(POSTALCODE, address.getPostalCode());
    }

}
