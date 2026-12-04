package de.hrw.wi.customerTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import de.hrw.wi.business.Contact;

public class ContactTest {

    private static final String CUSTOMEREMAIL = "Bellinda@hotmail.de";
    private static final String CUSTOMERPHONE = "017646513287";

    private static final Contact CONTACT =
            new Contact("Max.Mustermann@hotmail.com", "017665495175");

    @Test
    void customerEmailTest() {
        CONTACT.setCustomerEMail(CUSTOMEREMAIL);
        assertEquals(CUSTOMEREMAIL, CONTACT.getCustomerEMail());
    }

    @Test
    void customerPhoneTest() {
        CONTACT.setCustomerPhone(CUSTOMERPHONE);
        assertEquals(CUSTOMERPHONE, CONTACT.getCustomerPhone());
    }

}
