package de.hrw.wi.persistence_customer;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import de.hrw.wi.persistence.dbunit.DBUnitExporter;

class CustomerReadDBTest {

    private static final String CUSTOMER_ID        = "19052023001";
    private static final String CUSTOMER_PRENAME   = "Sara";
    private static final String CUSTOMER_LASTNAME  = "Gutenberg";
    private static final String CUSTOMER_BIRTHDAY  = "21.06.1990";
    
    static ICustomerReadDB database;
    
    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        DBUnitExporter.main(null);
        database = new CustomerReadDB();
    }

    @Test
    void getCustomerByID() throws SQLException {
        assertEquals(CUSTOMER_ID,
                database.getCustomerByID(CUSTOMER_ID).getCustomerID());
        assertEquals(CUSTOMER_PRENAME,
                database.getCustomerByID(CUSTOMER_ID).getCustomerPrename());
        assertEquals(CUSTOMER_LASTNAME,
                database.getCustomerByID(CUSTOMER_ID).getCustomerLastname());
        assertEquals(CUSTOMER_BIRTHDAY,
                database.getCustomerByID(CUSTOMER_ID).getCustomerBirthday());
    }
    
    @Test
    void getCustomerByPrename() throws SQLException {
        
        assertEquals(CUSTOMER_ID,
                database.getCustomerByPrename(CUSTOMER_PRENAME).getCustomerID());
        assertEquals(CUSTOMER_PRENAME,
                database.getCustomerByPrename(CUSTOMER_PRENAME).getCustomerPrename());
        assertEquals(CUSTOMER_LASTNAME,
                database.getCustomerByPrename(CUSTOMER_PRENAME).getCustomerLastname());
        assertEquals(CUSTOMER_BIRTHDAY,
                database.getCustomerByPrename(CUSTOMER_PRENAME).getCustomerBirthday());
        
    }
    
    @Test
    void getCustomerByLastname() throws SQLException {
        
        assertEquals(CUSTOMER_ID,
                database.getCustomerByLastname(CUSTOMER_LASTNAME).getCustomerID());
        assertEquals(CUSTOMER_PRENAME,
                database.getCustomerByLastname(CUSTOMER_LASTNAME).getCustomerPrename());
        assertEquals(CUSTOMER_LASTNAME,
                database.getCustomerByLastname(CUSTOMER_LASTNAME).getCustomerLastname());
        assertEquals(CUSTOMER_BIRTHDAY,
                database.getCustomerByLastname(CUSTOMER_LASTNAME).getCustomerBirthday());
        
    }
    
    @Test
    void getCustomerByFullname() throws SQLException {
        
        assertEquals(CUSTOMER_ID,
        database.getCustomerByFullname(CUSTOMER_PRENAME, CUSTOMER_LASTNAME).getCustomerID());
        assertEquals(CUSTOMER_PRENAME,
        database.getCustomerByFullname(CUSTOMER_PRENAME, CUSTOMER_LASTNAME).getCustomerPrename());
        assertEquals(CUSTOMER_LASTNAME,
        database.getCustomerByFullname(CUSTOMER_PRENAME, CUSTOMER_LASTNAME).getCustomerLastname());
        assertEquals(CUSTOMER_BIRTHDAY,
        database.getCustomerByFullname(CUSTOMER_PRENAME, CUSTOMER_LASTNAME).getCustomerBirthday());
        
    }
    
    @Test
    void getCustomerByBirthday() throws SQLException {
        
        assertEquals(CUSTOMER_ID,
                database.getCustomerByBirthday(CUSTOMER_BIRTHDAY).getCustomerID());
        assertEquals(CUSTOMER_PRENAME,
                database.getCustomerByBirthday(CUSTOMER_BIRTHDAY).getCustomerPrename());
        assertEquals(CUSTOMER_LASTNAME,
                database.getCustomerByBirthday(CUSTOMER_BIRTHDAY).getCustomerLastname());
        assertEquals(CUSTOMER_BIRTHDAY,
                database.getCustomerByBirthday(CUSTOMER_BIRTHDAY).getCustomerBirthday());
        
    }
    
    @Test
    void getCustomerByPrenameAndBirthday() throws SQLException {
        
        assertEquals(CUSTOMER_ID,
                database.getCustomerByPrenameAndBirthday(
                CUSTOMER_PRENAME, CUSTOMER_BIRTHDAY).getCustomerID());
        assertEquals(CUSTOMER_PRENAME,
                database.getCustomerByPrenameAndBirthday(
                CUSTOMER_PRENAME, CUSTOMER_BIRTHDAY).getCustomerPrename());
        assertEquals(CUSTOMER_LASTNAME,
                database.getCustomerByPrenameAndBirthday(
                CUSTOMER_PRENAME, CUSTOMER_BIRTHDAY).getCustomerLastname());
        assertEquals(CUSTOMER_BIRTHDAY,
                database.getCustomerByPrenameAndBirthday(
                CUSTOMER_PRENAME, CUSTOMER_BIRTHDAY).getCustomerBirthday());
        
    }
    
    @Test
    void getCustomerByLastnameAndBirthday() throws SQLException {
        
        assertEquals(CUSTOMER_ID,
                database.getCustomerByLastnameAndBirthday(
                CUSTOMER_LASTNAME, CUSTOMER_BIRTHDAY).getCustomerID());
        assertEquals(CUSTOMER_PRENAME,
                database.getCustomerByLastnameAndBirthday(
                CUSTOMER_LASTNAME, CUSTOMER_BIRTHDAY).getCustomerPrename());
        assertEquals(CUSTOMER_LASTNAME,
                database.getCustomerByLastnameAndBirthday(
                CUSTOMER_LASTNAME, CUSTOMER_BIRTHDAY).getCustomerLastname());
        assertEquals(CUSTOMER_BIRTHDAY,
                database.getCustomerByLastnameAndBirthday(
                CUSTOMER_LASTNAME, CUSTOMER_BIRTHDAY).getCustomerBirthday());
        
    }
    
    @Test
    void getCustomerByFullnameAndBirthday() throws SQLException {
        
        assertEquals(CUSTOMER_ID,
                database.getCustomerByFullnameAndBirthday(
                CUSTOMER_PRENAME, CUSTOMER_LASTNAME, CUSTOMER_BIRTHDAY).getCustomerID());
        assertEquals(CUSTOMER_PRENAME,
                database.getCustomerByFullnameAndBirthday(
                CUSTOMER_PRENAME, CUSTOMER_LASTNAME, CUSTOMER_BIRTHDAY).getCustomerPrename());
        assertEquals(CUSTOMER_LASTNAME,
                database.getCustomerByFullnameAndBirthday(
                CUSTOMER_PRENAME, CUSTOMER_LASTNAME, CUSTOMER_BIRTHDAY).getCustomerLastname());
        assertEquals(CUSTOMER_BIRTHDAY,
                database.getCustomerByFullnameAndBirthday(
                CUSTOMER_PRENAME, CUSTOMER_LASTNAME, CUSTOMER_BIRTHDAY).getCustomerBirthday());
        
    }
    
    @Test
    void getAllCustomerList() throws SQLException {
        assertEquals(6,                 database.getAllCustomerList().size());
        assertEquals(false,             database.getAllCustomerList().isEmpty());
        assertEquals(CUSTOMER_ID,       database.getAllCustomerList().get(0).getCustomerID());
        assertEquals(CUSTOMER_PRENAME,  database.getAllCustomerList().get(0).getCustomerPrename());
        assertEquals(CUSTOMER_LASTNAME, database.getAllCustomerList().get(0).getCustomerLastname());
        assertEquals(CUSTOMER_BIRTHDAY, database.getAllCustomerList().get(0).getCustomerBirthday());
    }
    
    @Test
    void getAllCustomerSet() throws SQLException {
        assertEquals(6,                 database.getAllCustomerSet().size());
        assertEquals(false,             database.getAllCustomerSet().isEmpty());
    }
    
    @Test
    void existCustomerByID() throws SQLException {
        assertEquals(true, database.existCustomerByID(CUSTOMER_ID));
    }

}
