package de.hrw.wi.persistence_address;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import de.hrw.wi.persistence.dbunit.DBUnitExporter;

class AddressReadDBTest {

    static IAddressReadDB database;
    
    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        DBUnitExporter.main(null);
        database = new AddressReadDB();
    }

    @Test
    void getAddressByIDTest() throws SQLException {
        String id = "08062023005";
        assertEquals(id, database.getAddressByID(id).getAddressID());
        assertEquals("Sommer Str", database.getAddressByID(id).getStreet());
        assertEquals("15", database.getAddressByID(id).getStreetnumber());
        assertEquals(null, database.getAddressByID("sjknwjkefnwjk"));
    }
    
    @Test
    void getAllAddressesListTest() throws SQLException {
        assertEquals(false, database.getAllAddressesList().isEmpty());
        assertEquals(6, database.getAllAddressesList().size());
        assertEquals("08062023004", database.getAllAddressesList().get(3).getAddressID());
        assertEquals("08062023006", database.getAllAddressesList().get(5).getAddressID());
        assertEquals("qwe", database.getAllAddressesList().get(4).getAffix());
    }
    
    @Test
    void getAllAddressesSetTest() throws SQLException {
        assertEquals(6, database.getAllAddressesSet().size());
        assertEquals(false, database.getAllAddressesSet().isEmpty());
    }
    
    @Test
    void existAddressByIDTest() throws SQLException {
        assertEquals(true,  database.existAddressByID("08062023001"));
        assertEquals(true,  database.existAddressByID("08062023002"));
        assertEquals(true,  database.existAddressByID("08062023003"));
        assertEquals(false, database.existAddressByID("08062023012"));
        assertEquals(false, database.existAddressByID("10062023010"));
        assertEquals(false, database.existAddressByID("+#.efw"));
    }

}
