package de.hrw.wi.dtotest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import de.hrw.wi.dto.AddressDTO;
import de.hrw.wi.dto.ContactDTO;
import de.hrw.wi.dto.CustomerDTO;

class CustomerDTOTest {

    private static final String CUSTOMERID          = "18052023001";
    private static final String CUSTOMERPRENAME     = "Anna";
    private static final String CUSTOMERLASTNAME    = "Bernhard";
    private static final String GENDER              = "weiblich";
    private static final String CUSTOMERBIRTHDAY    = "21.06.2023";

    private static final CustomerDTO CUSTOMERDTO = new CustomerDTO(CUSTOMERID,
                                                                   "Melanie",
                                                                   "Krone",
                                                                   "divers",
                                                                   "22.05.2023",
                                                                   null,
                                                                   null);
    
    private static final AddressDTO ADRESSE = new AddressDTO("08062023001", 
                                                             "Friedrichshafener Straße",
                                                             "No Affix", 
                                                             "8", 
                                                             "Friedrichshafen", 
                                                             "Germany", 
                                                             "88045");
    
    private static final ContactDTO CONTACT = new ContactDTO("anna.bernhard@gmail.de",
                                                             "017612345678");

    @Test
    void customerIDtest() {
        assertEquals(CUSTOMERID, CUSTOMERDTO.getCustomerID());
    }

    @Test
    void customerPrenameTest() {
        CUSTOMERDTO.setCustomerPrename(CUSTOMERPRENAME);
        assertEquals(CUSTOMERPRENAME, CUSTOMERDTO.getCustomerPrename());
    }

    @Test
    void customerLastnameTest() {
        CUSTOMERDTO.setCustomerLastname(CUSTOMERLASTNAME);
        assertEquals(CUSTOMERLASTNAME, CUSTOMERDTO.getCustomerLastname());
    }

    @Test
    void customerGenderTest() {
        CUSTOMERDTO.setGender(GENDER);
        assertEquals(GENDER, CUSTOMERDTO.getGender());
    }

    @Test
    void customerBithdayTest() {
        CUSTOMERDTO.setCustomerBirthday(CUSTOMERBIRTHDAY);
        assertEquals(CUSTOMERBIRTHDAY, CUSTOMERDTO.getCustomerBirthday());
    }

    @Test
    void customerAddressTest() {
        CUSTOMERDTO.setAdresse(ADRESSE);
        assertEquals(ADRESSE, CUSTOMERDTO.getAdresse());
    }

    @Test
    void customerConatctTest() {
        CUSTOMERDTO.setContact(CONTACT);
        assertEquals(CONTACT, CUSTOMERDTO.getContact());
    }

}
