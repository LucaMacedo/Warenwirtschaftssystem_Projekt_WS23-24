package de.hrw.wi.customerTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import de.hrw.wi.business.Customer;

public class CustomerTest {

    private static final String CUSTOMERPRENAME = "Dieter";
    private static final String CUSTOMERLASTNAME = "Bohlen";
    private static final String GENDER = "Männlich";
    private static final String CUSTOMERBIRTHDAY = "07.02.1954";

    private Customer customer;

    @BeforeEach
    public void setUp() {
        customer = new Customer();
    }

    @Test
    public void testCustomerPrename() {
        customer.setCustomerPrename(CUSTOMERPRENAME);
        assertEquals(CUSTOMERPRENAME, customer.getCustomerPrename());
    }

    @Test
    public void testCustomerLastname() {
        customer.setCustomerLastname(CUSTOMERLASTNAME);
        assertEquals(CUSTOMERLASTNAME, customer.getCustomerLastname());
    }

    @Test
    public void testCustomerGender() {
        customer.setGender(GENDER);
        assertEquals(GENDER, customer.getGender());
    }

    @Test
    public void testCustomerBirthday() {
        customer.setCustomerBirthday(CUSTOMERBIRTHDAY);
        assertEquals(CUSTOMERBIRTHDAY, customer.getCustomerBirthday());
    }

}
