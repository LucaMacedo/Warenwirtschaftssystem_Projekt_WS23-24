package de.hrw.wi.dtotest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import de.hrw.wi.dto.AddressDTO;

public class AddressDTOTest {

    private static final String STREET = "Friedrichshafener Straße";
    private static final String AFFIX = "No Affix";
    private static final String STREETNUMBER = "8";
    private static final String CITY = "Friedrichshafen";
    private static final String COUNTRY = "Germany";
    private static final String POSTALCODE = "88045";

    AddressDTO addressDTO = new AddressDTO("08062023001", "Delitzscher Straße",
            "9", "", "Weingarten", "Schweiz", "88089");

    @Test
    void streetTest() {
        addressDTO.setStreet(STREET);
        assertEquals(STREET, addressDTO.getStreet());
    }

    @Test
    void affixTest() {
        addressDTO.setAffix(AFFIX);
        assertEquals(AFFIX, addressDTO.getAffix());
    }

    @Test
    void streetnumberTest() {
        addressDTO.setStreetnumber(STREETNUMBER);
        assertEquals(STREETNUMBER, addressDTO.getStreetnumber());
    }

    @Test
    void cityTest() {
        addressDTO.setCity(CITY);
        assertEquals(CITY, addressDTO.getCity());
    }

    @Test
    void countryTest() {
        addressDTO.setCountry(COUNTRY);
        assertEquals(COUNTRY, addressDTO.getCountry());
    }

    @Test
    void postalCodeTest() {
        addressDTO.setPostalCode(POSTALCODE);
        assertEquals(POSTALCODE, addressDTO.getPostalCode());
    }

}
