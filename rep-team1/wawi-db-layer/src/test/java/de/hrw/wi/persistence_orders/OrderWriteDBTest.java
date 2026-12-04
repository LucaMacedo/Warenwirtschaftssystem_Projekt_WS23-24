package de.hrw.wi.persistence_orders;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.persistence.PersistenceException;
import de.hrw.wi.persistence.dbunit.DBUnitExporter;
import de.hrw.wi.persistence_order.IOrderReadDB;
import de.hrw.wi.persistence_order.IOrderWriteDB;
import de.hrw.wi.persistence_order.OrderReadDB;
import de.hrw.wi.persistence_order.OrderWriteDB;

class OrderWriteDBTest {

    private static final String URL = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static final String UNVALID = "Operation Failed Unvalid Object by function: ";

    static IOrderWriteDB    databaseWrite;
    static IOrderReadDB     databaseRead;

    IDatabaseTester testData;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        DBUnitExporter.main(null);
        databaseWrite = new OrderWriteDB();
        databaseRead = new OrderReadDB();
    }

    @BeforeEach
    void setUp() throws Exception {
        testData = new JdbcDatabaseTester("org.hsqldb.jdbcDriver", URL, USER, PASSWORD);
        IDataSet dataSet = new FlatXmlDataSetBuilder().build(new File("db_full_export.xml"));
        testData.setDataSet(dataSet);
        testData.onSetup();
    }

    String no = "false";
    String id = "14062023001";

    List<PositionDTO> positionList = new ArrayList<PositionDTO>();

    OrderDTO order = new OrderDTO(id, "19052023003", "14.06.2023", "19:42", 1002, 45, positionList);
    CustomerDTO customer = 
            new CustomerDTO(
                    "19052023002", "", "", "", "", new AddressDTO(), new ContactDTO("", ""));
    
    
    @Test
    void addOrderTest() throws SQLException {

        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(6, databaseRead.getAllOrderList().size());

        assertEquals(id, databaseWrite.addOrder(order));

        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(7, databaseRead.getAllOrderList().size());
        assertEquals(id, databaseRead.getOrderByID(id).getOrderID());
        
    }

    @Test
    void addOrderTest1() throws SQLException {
        try {
            databaseWrite.addOrder(null);

        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }
    }

    @Test
    void updateOrderTest() throws SQLException {

        String dot = ".";
        Date date = new Date();
        @SuppressWarnings("deprecation")
        String checkDate = date.toLocaleString().substring(0, 2) + dot
                + date.toLocaleString().substring(3, 5) + dot 
                + date.toLocaleString().substring(6, 10);
        
        String newDate = "21.12.1994";
        String newDate2 = "11.11.1111";

        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(6, databaseRead.getAllOrderList().size());
        
        order.setDate(newDate);
        
        assertEquals(id, databaseWrite.updateOrder(order));

        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(7, databaseRead.getAllOrderList().size());
        assertEquals(id, databaseRead.getOrderByID(id).getOrderID());
        assertEquals(checkDate, databaseRead.getOrderByID(id).getDate());
        
        order.setDate(newDate2);

        assertEquals(id, databaseWrite.updateOrder(order));

        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(7, databaseRead.getAllOrderList().size());
        assertEquals(id, databaseRead.getOrderByID(id).getOrderID());
        assertEquals(newDate2, databaseRead.getOrderByID(id).getDate());

        try {
            databaseWrite.updateOrder(null);

        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }

    }

    @Test
    void updateOrderTest1() throws SQLException {
        try {
            databaseWrite.updateOrder(null);

        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }
    }

    @Test
    void deleateOrderTest() throws SQLException {

        Date date = new Date();
        @SuppressWarnings("deprecation")
        String dateID = date.toLocaleString().substring(0, 2)
                + date.toLocaleString().substring(3, 5) + date.toLocaleString().substring(6, 10);

        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(6, databaseRead.getAllOrderList().size());

        assertEquals(id, databaseWrite.addOrder(order));
        assertEquals(dateID
                + "001", databaseWrite.addOrder(order));
        assertEquals(dateID
                + "002", databaseWrite.addOrder(order));

        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(9, databaseRead.getAllOrderList().size());

        databaseWrite.deleteOrder(order);

        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(8, databaseRead.getAllOrderList().size());
        
    }

    @Test
    void deleateOrderTest1() throws SQLException {
        try {
            databaseWrite.deleteOrder(null);

        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }
    }
    
    @Test
    void deleteAllOrdersWithCustomerIDTest() throws SQLException {
        
        CustomerDTO cust = new CustomerDTO(
                "19052023001",
                "Mia",
                "",
                "",
                "09.12.1986",
                new AddressDTO(
                        "Carrer del Pare Bartomeu Salvà",
                        "",
                        "6",
                        "07600",
                        "S'Arenal",
                        "España",
                        ""),
                new ContactDTO(
                        "",
                        "+349279435677"));
        
        customer.getCustomerID();

        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(6, databaseRead.getAllOrderList().size());
        
        databaseWrite.deleteAllOrdersWithCustomerID(cust);
        
        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(4, databaseRead.getAllOrderList().size());
        
    }

    @Test
    void deleteAllOrdersWithCustomerIDTest1() throws SQLException {
        try {
            databaseWrite.deleteAllOrdersWithCustomerID(null);

        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }
    }

    @Test
    void existOrderIDTest() throws Exception {
        
        assertEquals(true, databaseWrite.existOrderID("19052023001001"));
        assertEquals(true, databaseWrite.existOrderID("19052023003002"));
        assertEquals(true, databaseWrite.existOrderID("19052023001002"));
        assertEquals(false, databaseWrite.existOrderID("qwertzuiopasdfasd"));
        assertEquals(false, databaseWrite.existOrderID("74182023001741852"));
        assertEquals(false, databaseWrite.existOrderID("19052023001741852"));

    }
    
    String yes = "true";
    
    @Test
    void activateOrderTest() throws Exception {
        
        databaseWrite.addOrder(order);
        
        assertEquals(no, order.getCanceled());
        assertEquals(true,  databaseWrite.cancelOrder(order));
        
        order = databaseRead.getOrderByID(order.getOrderID());
        
        assertEquals(yes,  order.getCanceled());
        assertEquals(true, databaseWrite.activateOrder(order));
        
        order = databaseRead.getOrderByID(order.getOrderID());
        
        assertEquals(no, order.getCanceled());

    }
    
    @Test
    void cancelOrderOrderTest() throws Exception {
        
        databaseWrite.addOrder(order);
        
        assertEquals(no, order.getCanceled());
        assertEquals(true,  databaseWrite.cancelOrder(order));
        
        order = databaseRead.getOrderByID(order.getOrderID());
        
        assertEquals(yes,  order.getCanceled());
        assertEquals(true, databaseWrite.activateOrder(order));
        
        order = databaseRead.getOrderByID(order.getOrderID());
        
        assertEquals(no, order.getCanceled());

    }
    
    @Test
    void deliverOrderTest() throws Exception {
        
        databaseWrite.addOrder(order);
        
        assertEquals(no, order.getDelivered());
        assertEquals(true,  databaseWrite.deliverOrder(order));
        
        order = databaseRead.getOrderByID(order.getOrderID());
        
        assertEquals(yes,  order.getDelivered()); 

    }
    
    @Test
    void canceledAllOrdersWithCustomerID() throws SQLException {

        customer.getCustomerID();
        
        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(6, databaseRead.getAllOrderList().size());
        
        databaseWrite.canceledAllOrdersWithCustomerID(customer);

        assertEquals(false, databaseRead.getAllOrderList().isEmpty());
        assertEquals(6, databaseRead.getAllOrderList().size());
    }
    
}
