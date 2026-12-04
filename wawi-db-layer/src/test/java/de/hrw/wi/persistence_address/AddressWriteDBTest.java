package de.hrw.wi.persistence_address;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
import de.hrw.wi.persistence.dbunit.DBUnitExporter;

class AddressWriteDBTest {

    private static final String URL = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static final String ID6 = "08062023006";
    private static final String ID3 = "08062023003";

    static IAddressReadDB databaseRead;
    static IAddressWriteDB databaseWrite;
    IDatabaseTester testData;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        DBUnitExporter.main(null);
        databaseRead = new AddressReadDB();
        databaseWrite = new AddressWriteDB();
    }

    @BeforeEach
    void setUp() throws Exception {
        testData = new JdbcDatabaseTester("org.hsqldb.jdbcDriver", URL, USER, PASSWORD);
        IDataSet dataSet = new FlatXmlDataSetBuilder().build(new File("db_full_export.xml"));
        testData.setDataSet(dataSet);
        testData.onSetup();
    }

    @Test
    void addAddressTest() throws SQLException {

        Date date = new Date();
        @SuppressWarnings("deprecation")
        String dateID = date.toLocaleString().substring(0, 2)
                + date.toLocaleString().substring(3, 5) + date.toLocaleString().substring(6, 10);

        assertEquals(false, databaseRead.getAllAddressesList().isEmpty());
        assertEquals(6, databaseRead.getAllAddressesList().size());

        assertEquals(dateID
                + "001", databaseWrite.addAddress(new AddressDTO("", "", "", "", "", "", "")));

        assertEquals(dateID
                + "002", databaseWrite.addAddress(new AddressDTO("", "", "", "", "", "", "")));

        assertEquals(dateID
                + "003", databaseWrite.addAddress(new AddressDTO("", "", "", "", "", "", "")));

        assertEquals(dateID
                + "004", databaseWrite.addAddress(new AddressDTO("", "", "", "", "", "", "")));

        assertEquals(false, databaseRead.getAllAddressesList().isEmpty());
        assertEquals(10, databaseRead.getAllAddressesList().size());

        String id = "12345678910";

        assertEquals(id, databaseWrite.addAddress(new AddressDTO(id, "", "", "", "", "", "")));

        id = "00000000000";
        String checkValue = "def";

        assertEquals(id, databaseWrite
                .addAddress(new AddressDTO(id, "abc", checkValue, "ghi", "jkl", "mno", "pqr")));

        assertEquals(false, databaseRead.getAllAddressesList().isEmpty());
        assertEquals(12, databaseRead.getAllAddressesList().size());
        assertEquals(checkValue, databaseRead.getAddressByID(id).getStreetnumber());

    }

    @Test
    void updateAddressTest() throws SQLException {

        assertEquals(false, databaseRead.getAllAddressesList().isEmpty());
        assertEquals(6, databaseRead.getAllAddressesList().size());

        String id = "08062023001";
        String checkValue = "Test";

        AddressDTO address = databaseRead.getAddressByID(id);
        address.setStreet(checkValue);

        assertEquals("Delitzscher Str", databaseRead.getAddressByID(id).getStreet());
        assertEquals(id, databaseWrite.updateAddress(address));
        assertEquals(checkValue, databaseRead.getAddressByID(id).getStreet());
        assertEquals("14", databaseRead.getAddressByID(id).getStreetnumber());
        assertEquals(false, databaseRead.getAllAddressesList().isEmpty());
        assertEquals(6, databaseRead.getAllAddressesList().size());

        id = "08062023002";
        checkValue = "Test2";

        address = databaseRead.getAddressByID(id);
        address.setStreet(checkValue);

        assertEquals("Frankfurter Str", databaseRead.getAddressByID(id).getStreet());
        assertEquals(id, databaseWrite.updateAddress(address));
        assertEquals(checkValue, databaseRead.getAddressByID(id).getStreet());
        assertEquals("13", databaseRead.getAddressByID(id).getStreetnumber());
        assertEquals(false, databaseRead.getAllAddressesList().isEmpty());
        assertEquals(6, databaseRead.getAllAddressesList().size());

        id = ID3;
        checkValue = "Test3";

        address = databaseRead.getAddressByID(id);
        address.setStreet(checkValue);
        address.setCountry(checkValue);

        assertEquals("London", databaseRead.getAddressByID(id).getCity());
        assertEquals(id, databaseWrite.updateAddress(address));
        assertEquals(checkValue, databaseRead.getAddressByID(id).getStreet());
        assertEquals(checkValue, databaseRead.getAddressByID(id).getCountry());
        assertEquals(false, databaseRead.getAllAddressesList().isEmpty());
        assertEquals(6, databaseRead.getAllAddressesList().size());

    }

    @Test
    void removeAddressTest() throws SQLException {

        assertEquals(false, databaseRead.getAllAddressesList().isEmpty());
        assertEquals(6, databaseRead.getAllAddressesList().size());
        // String id = "08062023006";
        String id = ID6;
        AddressDTO address = databaseRead.getAddressByID(id);

        assertEquals(id, databaseWrite.removeAddress(address));
        assertEquals(false, databaseRead.getAllAddressesList().isEmpty());
        assertEquals(5, databaseRead.getAllAddressesList().size());

    }

    @Test
    void setActiveAddressTest() throws Exception {

        assertEquals(false, databaseRead.getAllAddressesList().isEmpty());
        assertEquals(6, databaseRead.getAllAddressesList().size());

        String id = ID6;
        String checkValue = "Test1";

        AddressDTO address = databaseRead.getAddressByID(id);
        address.setStreet(checkValue);

        assertEquals(true, databaseWrite.setActiveAddress(address));

    }

    @Test
    void setInactiveAddressTest() throws Exception {

        assertEquals(false, databaseRead.getAllAddressesList().isEmpty());
        assertEquals(6, databaseRead.getAllAddressesList().size());

        String id = ID3;
        String checkValue = "Test4";

        AddressDTO address = databaseRead.getAddressByID(id);
        address.setStreet(checkValue);

        assertEquals(true, databaseWrite.setInactiveAddress(address));

    }

}
