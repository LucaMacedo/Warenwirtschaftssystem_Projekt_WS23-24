package de.hrw.wi.dtotest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import de.hrw.wi.dto.ContactDTO;

public class ContactDTOTest {

    private static final String CUSTOMEREMAIL = "anna.bernhard@gmail.de";
    private static final String CUSTOMEREMAIL2 = "Chiara.Musterfrau@gmail.com";
    private static final String CUSTOMERPHONE = "017612345678";
    private static final String CUSTOMERPHONE1 = "017612345679";
    private static final String CUSTOMERPHONE2 = "017678945612";

    private static final ContactDTO CONTACTDTO =
            new ContactDTO(CUSTOMEREMAIL2, CUSTOMERPHONE2);

    @Test
    void setCustomerEmailTest() {
        CONTACTDTO.setCustomerEMail(CUSTOMEREMAIL);
        assertEquals(CUSTOMEREMAIL, CONTACTDTO.getCustomerEMail());
    }
    
    @Test
    void getcustomerEmailTest() {
        CONTACTDTO.getCustomerEMail();
        assertEquals(CUSTOMEREMAIL2, CONTACTDTO.getCustomerEMail());
    }


    @Test
    void setCustomerPhoneTest() {
        CONTACTDTO.setCustomerPhone(CUSTOMERPHONE);
        assertEquals(CUSTOMERPHONE, CONTACTDTO.getCustomerPhone());
    }
    
    @Test
    void getCustomerPhoneTest() {
        CONTACTDTO.getCustomerPhone();
        assertEquals(CUSTOMERPHONE, CONTACTDTO.getCustomerPhone());
    }
    @Test
    void customerPhoneTest1() {
        CONTACTDTO.setCustomerPhone(CUSTOMERPHONE1);
        assertEquals(CUSTOMERPHONE1, CONTACTDTO.getCustomerPhone());
    }

}
