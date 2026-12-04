package de.hrw.wi.persistence_customer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.io.File;
import java.sql.SQLException;
import java.util.Date;

import org.dbunit.IDatabaseTester;
import org.dbunit.JdbcDatabaseTester;
import org.dbunit.dataset.IDataSet;
import org.dbunit.dataset.xml.FlatXmlDataSetBuilder;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import de.hrw.wi.dto.AddressDTO;
import de.hrw.wi.dto.ContactDTO;
import de.hrw.wi.dto.CustomerDTO;
import de.hrw.wi.persistence.PersistenceException;
import de.hrw.wi.persistence.dbunit.DBUnitExporter;

class CustomerWriteDBTest {

    private static final String URL = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";

    private static final String USER = "sa";
    private static final String PASSWORD = "";

    private static final String CUSTOMER_ID_1 = "19052023001";
    private static final String CUSTOMER_ID_2 = "19052023002";
    private static final String FEMALE = "female";
    private static final String GERMANY = "Germany";
    private static final String UNVALID = "Operation Failed Unvalid Object by function: ";
    private static final String ID = "08062023005";

    static ICustomerWriteDB databaseWrite;
    static ICustomerReadDB databaseRead;

    IDatabaseTester testData;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        DBUnitExporter.main(null);
        databaseWrite = new CustomerWriteDB();
        databaseRead = new CustomerReadDB();
    }

    @BeforeEach
    void setUp() throws Exception {
        testData = new JdbcDatabaseTester("org.hsqldb.jdbcDriver", URL, USER, PASSWORD);
        IDataSet dataSet = new FlatXmlDataSetBuilder().build(new File("db_full_export.xml"));
        testData.setDataSet(dataSet);
        testData.onSetup();
    }

    @Test
    void addCustomerTest() throws SQLException {

        Date date = new Date();
        @SuppressWarnings("deprecation")
        String dateID = date.toLocaleString().substring(0, 2)
                + date.toLocaleString().substring(3, 5) + date.toLocaleString().substring(6, 10);

        // Keine ID wird angegeben ("")
        assertEquals(dateID
                + "001",
                databaseWrite
                        .addCustomer(new CustomerDTO("", "Beate", "Granate", FEMALE, "05.01.1990",
                                new AddressDTO("08062023001", "Kalkhof", "122", "98631", "Grabfeld",
                                        GERMANY, "xyz"),
                                new ContactDTO("beate.granate@hotmail.com", "+4978512478"))));
        // Keine ID wird angegeben (null)
        assertEquals(dateID
                + "002",
                databaseWrite
                        .addCustomer(new CustomerDTO(null, "Balek", "Vodkae", "male", "15.05.1992",
                                new AddressDTO("08062023002", "Carrer de na Toni", "14", "07650",
                                        "Santanyí", "Spain", "Mallorca"),
                                new ContactDTO("balek.Vodkae@web.de", "+348735623507"))));

        // Wunsch ID wird angegeben
        String wunschID = "21121994001";
        assertEquals(wunschID,
                databaseWrite.addCustomer(new CustomerDTO(wunschID, "A", "B", "", "C",
                        new AddressDTO("20032023001", "D", "E", "F", "G", "H", "I"),
                        new ContactDTO("J", "K"))));

        // Wunsch ID wird angegeben / ungültig: da zu wenig Stellen (vorraussetzung 11 Stellen)
        wunschID = "123";
        try {
            databaseWrite.addCustomer(new CustomerDTO(wunschID, "1", "2", "3", "4",
                    new AddressDTO("99", "5", "16", "90", "8", "9", "10"),
                    new ContactDTO("11", "12")));
            assertTrue(false);
        } catch (PersistenceException e) {
            assertTrue(true);
        }

        // Wunsch ID wird angegeben / ungültig: da zu vile Stellen (vorraussetzung 11 Stellen)
        wunschID = "1234561234";
        String testName = "Julia";
        String testAffix = "Bierkönig";
        String testEMAil = "Mia.Julia@hotmail.de";
        try {
            assertEquals(wunschID, databaseWrite.addCustomer(new CustomerDTO(wunschID, "Mia",
                    testName, "", "09.12.1986", new AddressDTO("Carrer del Pare Bartomeu Salvà", "",
                            "6", "07600", "S'Arenal", "España", testAffix),
                    new ContactDTO(testEMAil, "+349279435677"))));
            assertTrue(false);
        } catch (PersistenceException e) {
            assertTrue(true);
        }

        // Schlampige, fehlende Angaben

        assertEquals(dateID
                + "003",
                databaseWrite.addCustomer(new CustomerDTO(null, "Maxxx", null, "", null,
                        new AddressDTO("", "Müller#$traße", "", "xxy23y4zz42", "---", null,
                                "jenweifnw"),
                        null)));

        assertEquals(false, databaseRead.getAllCustomerList().isEmpty());
        assertEquals(false, databaseRead.getAllCustomerSet().isEmpty());
        assertEquals(10, databaseRead.getAllCustomerList().size());
        assertEquals(10, databaseRead.getAllCustomerSet().size());

    }

    @Test
    void addCustomerTest1() throws SQLException {
        try {
            databaseWrite.addCustomer(null);

        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }
    }

    @Test
    void checkAddressIsUsedByIDTest() throws Exception {

        assertEquals(true, databaseWrite.checkAddressIsUsedByID(ID));
        assertEquals(false, databaseWrite.checkAddressIsUsedByID("10062023009"));
        assertEquals(false, databaseWrite.checkAddressIsUsedByID("12345678911"));
        assertEquals(false, databaseWrite.checkAddressIsUsedByID("asdasdsdSSD"));

        String id = "19052023998";

        assertEquals(false, databaseWrite.checkAddressIsUsedByID(id));
        assertEquals(true, databaseWrite.checkAddressIsUsedByID(ID));

    }

    @Test
    void checkAddressIsUsedByIDTest1() throws Exception {
        try {
            databaseWrite.checkAddressIsUsedByID(null);

        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }
    }

    @Test
    void updateCustomerTest() throws SQLException {

        assertEquals(false, databaseRead.getAllCustomerList().isEmpty());
        assertEquals(false, databaseRead.getAllCustomerSet().isEmpty());
        assertEquals(6, databaseRead.getAllCustomerList().size());
        assertEquals(6, databaseRead.getAllCustomerSet().size());
        assertEquals(true, databaseRead.existCustomerByID(CUSTOMER_ID_1));

        CustomerDTO customer = databaseRead.getCustomerByID(CUSTOMER_ID_1);

        String lastName = "wlkqwkqlwklwk";
        String gender = "hfg";

        customer.setCustomerLastname(lastName);
        customer.setGender(gender);

        databaseWrite.updateCustomer(customer);

        assertEquals(false, databaseRead.getAllCustomerList().isEmpty());
        assertEquals(false, databaseRead.getAllCustomerSet().isEmpty());
        assertEquals(6, databaseRead.getAllCustomerList().size());
        assertEquals(6, databaseRead.getAllCustomerSet().size());
        assertEquals(true, databaseRead.existCustomerByID(CUSTOMER_ID_1));

        assertEquals(lastName, databaseRead.getCustomerByID(CUSTOMER_ID_1).getCustomerLastname());
        assertEquals(gender, databaseRead.getCustomerByID(CUSTOMER_ID_1).getGender());

    }

    @Test
    void updateCustomerTest1() throws SQLException {
        try {
            databaseWrite.updateCustomer(null);

        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }
    }

    @Test
    void existCustomerIDTest() throws Exception {

        assertEquals(true, databaseWrite.existCustomerID(CUSTOMER_ID_1));
        assertEquals(true, databaseWrite.existCustomerID(CUSTOMER_ID_2));
        assertEquals(true, databaseWrite.existCustomerID("19052023003"));
        assertEquals(false, databaseWrite.existCustomerID("19052023012"));
        assertEquals(false, databaseWrite.existCustomerID("00000000000"));
        assertEquals(false, databaseWrite.existCustomerID("kkejfoiefww"));

        String id = "19052023999";

        assertEquals(false, databaseWrite.existCustomerID(id));
        assertEquals(true, databaseWrite.existCustomerID(CUSTOMER_ID_2));

    }

    @Test
    void existCustomerIDTest1() throws Exception {
        try {
            databaseWrite.existCustomerID(null);

        } catch (PersistenceException e) {
            assertEquals("Operation Failed Unvalid ID by function: existCustomerID",
                    e.getMessage());
        }
    }

    @Test
    void removeCustomerTest() throws Exception {

        CustomerDTO customer =
                new CustomerDTO(ID, "Melanie", "Krone", "divers", "22.05.2023", null, null);

        assertEquals(false, databaseRead.getAllCustomerList().isEmpty());
        assertEquals(false, databaseRead.getAllCustomerSet().isEmpty());

        databaseWrite.addCustomer(customer);
        databaseWrite.removeCustomer(customer);

        assertEquals(6, databaseRead.getAllCustomerList().size());
        assertEquals(6, databaseRead.getAllCustomerSet().size());

        // IDataSet dataSet = testData.getConnection().createDataSet();
        // IDataSet dataSet1 = new FlatXmlDataSetBuilder().build(new
        // File("removeCustomerTest.xml"));
        //
        // Assertion.assertEquals(dataSet1, dataSet);
    }

    @Test
    void removeCustomerTest1() throws SQLException {
        try {
            databaseWrite.removeCustomer(null);

        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }
    }

}
