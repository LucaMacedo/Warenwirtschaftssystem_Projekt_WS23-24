package de.hrw.wi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.SQLException;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import de.hrw.wi.business.Address;
import de.hrw.wi.business.Contact;
import de.hrw.wi.business.Customer;
import de.hrw.wi.customer.CustomerService;
import de.hrw.wi.customer.ICustomerService;
import de.hrw.wi.databaseSetup.InitialDatabaseSetup;
import de.hrw.wi.order.OrderService;
import de.hrw.wi.persistence_customer.CustomerReadDB;
import de.hrw.wi.persistence_customer.CustomerWriteDB;
import de.hrw.wi.persistence_order.OrderReadDB;
import de.hrw.wi.persistence_order.OrderWriteDB;

class CustomerServiceIntegrationTest {

    private ICustomerService customerService;
    private static final String ADRESSID = "08062023001";

    private static final Address ADRESS = new Address(ADRESSID, "Aisteg Straße", "Erster Stock 1a",
            "26", "Kressbronn", "Germany", "88048");
    private static final Contact CONTACT = new Contact("regina@gmail.de", "017615975378");
    private static final String CUSTOMERID2 = "21052023001";
    private static final String CUSTOMERID3 = "19052023001";
    private static final String CUSTOMERPRENAME = "Sara";
    private static final String FEMALE = "female";
    private static final String DATUM = "21.06.1990";

    private Customer customerTest = new Customer(CUSTOMERID2, "Chiquita", "Hampelmann", "divers",
            "25.05.2000", ADRESS, CONTACT);

    // Customer 1 aus DB
    //private Address adresse2 =
    //        new Address(ADRESSID, "Karlstr.", "12", "88099", "FN", "Ungarn", "5.Stock");
    //private Contact contact2 = new Contact("sara.g@gamil.com", "015167876");
    //private Customer customer2 = new Customer(CUSTOMERID3, CUSTOMERPRENAME, "Gutenberg", FEMALE,
    //        DATUM, adresse2, contact2);

    private static final String CUSTOMERID1 = "19052023002";

    @BeforeEach
    void setUp() throws Exception {
        InitialDatabaseSetup.main(null);
        customerService = new CustomerService(new CustomerReadDB(), new CustomerWriteDB(),
                new OrderService(new OrderReadDB(), new OrderWriteDB()));
    }

    @Test
    void addCustomerTest() throws SQLException {

        boolean id = customerService.addCustomer(customerTest);
        assertEquals(true, id);
        boolean empty = customerService.addCustomer(null);
        assertEquals(false, empty);
    }

    @Test
    void updateCustomerTest() throws SQLException {
        assertEquals(true, customerService.updateCustomer(customerTest));
        assertEquals(false, customerService.updateCustomer(null));

    }

    
    //@Test void deleteCustomerTest() throws SQLException {
      
    //    boolean id = customerService.deleteCustomer(customerMock); assertEquals(true, id); boolean
    //    empty = customerService.deleteCustomer(null); assertEquals(false, empty); }
    
    //}

    @Test
    void getCustomerByIDTest() throws SQLException {

        Customer customer = customerService.getCustomerByID(CUSTOMERID1);
        assertEquals("14.05.1995", customer.getCustomerBirthday());
    }

    @Test
    void getCustomerByPrenameTest() throws SQLException {
        Customer customer = customerService.getCustomerByPrename("Uwe");
        assertEquals("male", customer.getGender());
    }

    @Test
    void getCustomerByFullnameTest() throws SQLException {
        Customer customer = customerService.getCustomerByFullname("Dua", "Lipa");
        assertEquals("19052023003", customer.getCustomerID());
    }

    @Test
    void getCustomerByLastnameTest() throws SQLException {
        Customer customer = customerService.getCustomerByLastname("Lindenberg");
        assertEquals("19052023004", customer.getCustomerID());
    }

    @Test
    void getCustomerByBirthdayTest() throws SQLException {
        Customer customer = customerService.getCustomerByBirthday("22.08.1995");
        assertEquals(FEMALE, customer.getGender());
    }

    @Test
    void getCustomerByPrenameAndBirthdayTest() throws SQLException {
        Customer customer = customerService.getCustomerByPrenameAndBirthday(CUSTOMERPRENAME, DATUM);
        assertEquals(CUSTOMERID3, customer.getCustomerID());
    }

    String custId = "19052023006";

    void getCustomerByLastnameAndBirthdayTest() throws SQLException {
        Customer customer =
                customerService.getCustomerByLastnameAndBirthday("Sommer", "17.12.1988");
        assertEquals(custId, customer.getCustomerID());

    }

    @Test
    void getCustomerByFullnameAndBirthdayTest() throws SQLException {
        Customer customer =
                customerService.getCustomerByFullnameAndBirthday("Leroy", "Sane", "11.01.1996");
        assertEquals(custId, customer.getCustomerID());

    }

    @Test
    void getAllCustomerListTest() throws SQLException {

        List<Customer> customer = customerService.getAllCustomerList();

        assertEquals(6, customer.size());
        assertEquals(false, customer.isEmpty());
        assertEquals(CUSTOMERID1, customer.get(1).getCustomerID());
    }

    @Test
    void getAllCustomerSetTest() throws SQLException {
        Set<Customer> customerSet = customerService.getAllCustomerSet();
        assertEquals(6, customerSet.size());
        assertEquals(false, customerSet.isEmpty());

    }

    @Test
    void existCustomerByIDTest() throws SQLException {
        assertEquals(true, customerService.existCustomerByID(CUSTOMERID1));
        assertEquals(false, customerService.existCustomerByID("21052023019"));
    }

    @Test
    void getBestCustomerMapTest() throws SQLException {
        double x = 648.32;
        assertEquals(3, customerService.getBestCustomerMap().size());
        assertEquals(true, customerService.getBestCustomerMap().containsValue(x));
    }

}
