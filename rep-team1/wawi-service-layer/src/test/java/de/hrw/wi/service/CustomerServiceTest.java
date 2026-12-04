package de.hrw.wi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import de.hrw.wi.business.Address;
import de.hrw.wi.business.Contact;
import de.hrw.wi.business.Customer;
import de.hrw.wi.customer.CustomerService;
import de.hrw.wi.customer.ICustomerService;
import de.hrw.wi.dto.AddressDTO;
import de.hrw.wi.dto.ContactDTO;
import de.hrw.wi.dto.CustomerDTO;
import de.hrw.wi.persistence_customer.ICustomerReadDB;
import de.hrw.wi.persistence_customer.ICustomerWriteDB;

public class CustomerServiceTest {

    private ICustomerReadDB customerRead;
    private ICustomerWriteDB customerWrite;
    private ICustomerService customerService;

    private static final String CUSTOMERID = "2005202301";
    private static final String CUSTOMERPRENAME = "Regina";
    private static final String CUSTOMERLASTNAME = "Stelzhammer";
    private static final String GENDER = "female";
    private static final String CUSTOMERBIRTHDAY = "21.02.1966";
    
    private static final Address ADRESSE = new Address(
            "08062023001",
            "Aisteg Straße",
            "Erster Stock 1a",
            "26", "Kressbronn",
            "Germany", "88048");
    private static final Contact CONTACT = new Contact(
            "regina@gmail.de",
            "017615975378");

    private Customer customerMock = new Customer(CUSTOMERID, CUSTOMERPRENAME, CUSTOMERLASTNAME,
            GENDER, CUSTOMERBIRTHDAY, ADRESSE, CONTACT);

    private AddressDTO adressDTO = new AddressDTO(
            "08062023002",
            "Kolumbanweg Starße",
            "22",
            "123",
            "Langenargen",
            "Deutschland",
            "88089");
    private ContactDTO contact = new ContactDTO("Kevin.AlleinZuhause@gmail.com", "017674185296");
    private CustomerDTO customerDTO = new CustomerDTO(CUSTOMERID, CUSTOMERPRENAME, CUSTOMERLASTNAME,
            GENDER, CUSTOMERBIRTHDAY, adressDTO, contact);

    @BeforeEach
    public void setup() throws Exception {
        
        customerRead = Mockito.mock(ICustomerReadDB.class);
        customerWrite = Mockito.mock(ICustomerWriteDB.class);
        when(customerWrite.addCustomer(any(CustomerDTO.class))).thenReturn(CUSTOMERID);
        when(customerWrite.updateCustomer(any(CustomerDTO.class))).thenReturn(CUSTOMERID);
        when(customerWrite.removeCustomer(any(CustomerDTO.class))).thenReturn(CUSTOMERID);
        when(customerRead.getCustomerByID(CUSTOMERID)).thenReturn(customerDTO);
        when(customerRead.getCustomerByPrename(CUSTOMERPRENAME)).thenReturn(customerDTO);
        when(customerRead.getCustomerByPrenameAndBirthday(CUSTOMERPRENAME, CUSTOMERBIRTHDAY))
                .thenReturn(customerDTO);
        when(customerRead.getCustomerByFullname(CUSTOMERPRENAME, CUSTOMERLASTNAME))
                .thenReturn(customerDTO);
        when(customerRead.getCustomerByLastname(CUSTOMERLASTNAME)).thenReturn(customerDTO);
        when(customerRead.getCustomerByBirthday(CUSTOMERBIRTHDAY)).thenReturn(customerDTO);
        when(customerRead.getCustomerByLastnameAndBirthday(CUSTOMERLASTNAME, CUSTOMERBIRTHDAY))
                .thenReturn(customerDTO);
        when(customerRead.getCustomerByFullnameAndBirthday(CUSTOMERPRENAME, CUSTOMERLASTNAME,
                CUSTOMERBIRTHDAY)).thenReturn(customerDTO);
        customerService = new CustomerService(customerRead, customerWrite);
        
    }

    @Test
    void addCustomerTest() throws SQLException {

        boolean id = customerService.addCustomer(customerMock);
        assertEquals(true, id);
        boolean empty = customerService.addCustomer(null);
        assertEquals(false, empty);
    }

    @Test
    void updateCustomerTest() throws SQLException {

        boolean id = customerService.updateCustomer(customerMock);
        assertEquals(true, id);
        boolean empty = customerService.updateCustomer(null);
        assertEquals(false, empty);

    }

    @Test
    void deleteCustomerTest() throws SQLException {

        boolean id = customerService.deleteCustomer(customerMock);
        assertEquals(true, id);
        boolean empty = customerService.deleteCustomer(null);
        assertEquals(false, empty);
    }

    @Test
    void getCustomerByIDTest() throws SQLException {

        Customer customer = customerService.getCustomerByID(CUSTOMERID);
        assertEquals(CUSTOMERBIRTHDAY, customer.getCustomerBirthday());
    }

    @Test
    void getCustomerByPrenameTest() throws SQLException {
        Customer customer = customerService.getCustomerByPrename(CUSTOMERPRENAME);
        assertEquals(CUSTOMERID, customer.getCustomerID());

    }

    @Test
    void getCustomerByFullnameTest() throws SQLException {
        Customer customer =
                customerService.getCustomerByFullname(CUSTOMERPRENAME, CUSTOMERLASTNAME);
        assertEquals(CUSTOMERID, customer.getCustomerID());
    }

    @Test
    void getCustomerByLastnameTest() throws SQLException {
        Customer customer = customerService.getCustomerByLastname(CUSTOMERLASTNAME);
        assertEquals(CUSTOMERID, customer.getCustomerID());
    }

    @Test
    void getCustomerByBirthdayTest() throws SQLException {
        Customer customer = customerService.getCustomerByBirthday(CUSTOMERBIRTHDAY);
        assertEquals(CUSTOMERID, customer.getCustomerID());
    }

    @Test
    void getCustomerByPrenameAndBirthdayTest() throws SQLException {
        Customer customer =
                customerService.getCustomerByPrenameAndBirthday(CUSTOMERPRENAME, CUSTOMERBIRTHDAY);
        assertEquals(CUSTOMERID, customer.getCustomerID());

    }

    @Test
    void getCustomerByLastnameAndBirthdayTest() throws SQLException {
        Customer customer = customerService.getCustomerByLastnameAndBirthday(CUSTOMERLASTNAME,
                CUSTOMERBIRTHDAY);
        assertEquals(CUSTOMERID, customer.getCustomerID());

    }

    @Test
    void getCustomerByFullnameAndBirthdayTest() throws SQLException {
        Customer customer = customerService.getCustomerByFullnameAndBirthday(CUSTOMERPRENAME,
                CUSTOMERLASTNAME, CUSTOMERBIRTHDAY);
        assertEquals(CUSTOMERID, customer.getCustomerID());

    }

}
