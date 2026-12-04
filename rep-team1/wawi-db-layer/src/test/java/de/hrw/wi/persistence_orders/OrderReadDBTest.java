package de.hrw.wi.persistence_orders;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;
import de.hrw.wi.persistence.dbunit.DBUnitExporter;
import de.hrw.wi.persistence_order.IOrderReadDB;
import de.hrw.wi.persistence_order.OrderReadDB;

class OrderReadDBTest {

    static IOrderReadDB database;
    String idProduct = "8806085948587";

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        DBUnitExporter.main(null);
        database = new OrderReadDB();
    }

    private static final String ORDERID = "19052023001001";
    private static final String CUSTOMERID = "19052023001";
    private static final String DATE = "10.05.2023";
    private static final String TIMESTAMP = "";
    private static final int VALUEEURO = 3;
    private static final int VALUECENT = 4;
    private static final List<PositionDTO> POSITIONS = null;

    private static final String POSITIONID = "19052023003";
    private static final int AMOUNT = 2;
    private static final String CANCELED = "false";

    private static final String PRODUCTNAME = "Apple";
    private static final String PRODUCTCODE = "0885909560462";
    private static final int SIZE = 3;
    private static final int PRICEEURO = 4;
    private static final int PRICECENT = 5;

    ProductDTO  product     = new ProductDTO(PRODUCTCODE, PRODUCTNAME, SIZE, PRICEEURO, PRICECENT);
    PositionDTO position    = new PositionDTO(POSITIONID, ORDERID, product, AMOUNT, CANCELED);

    OrderDTO order =
            new OrderDTO(ORDERID, CUSTOMERID, DATE, TIMESTAMP, VALUEEURO, VALUECENT, POSITIONS);

    @Test
    void getOrderByIDTest() throws SQLException {

        assertEquals(ORDERID, database.getOrderByID(ORDERID).getOrderID());
        assertEquals(CUSTOMERID, database.getOrderByID(ORDERID).getCustomerID());
        assertEquals(DATE, database.getOrderByID(ORDERID).getDate());

    }

    @Test
    void getAllOrderByProductListTest() throws SQLException {

        assertEquals(false, database.getAllOrderByProductList(product).isEmpty());
        assertEquals(1, database.getAllOrderByProductList(product).size());
        assertEquals(product.getProductID(), database.getAllOrderByProductList(product).get(0)
                .getPositions().get(1).getProduct().getProductID());

    }

    @Test
    void getAllOrderList() throws SQLException {

        assertEquals(false, database.getAllOrderList().isEmpty());
        assertEquals(6, database.getAllOrderList().size());
    }

    @Test
    void getAllOrderByDateListTest() throws SQLException {

        order.setDate("11.05.2023");

        assertEquals(false, database.getAllOrderByDateList(order).isEmpty());
        assertEquals(1, database.getAllOrderByDateList(order).size());
    }

    @Test
    void getAllOrderByProductList() throws SQLException {

        ProductDTO product2 = new ProductDTO(idProduct, "", 0, 0);
        assertEquals(false, database.getAllOrderByProductList(product2).isEmpty());
        assertEquals(2, database.getAllOrderByProductList(product2).size());

    }

    @Test
    void getAllOrderByCustomerList() throws SQLException {

        order.setCustomerID("19052023002");        
        assertEquals(false, database.getAllOrderByCustomerList(order).isEmpty());
        assertEquals(2, database.getAllOrderByCustomerList(order).size());
        assertEquals(order.getCustomerID(), 
                database.getAllOrderByCustomerList(order).get(0).getCustomerID());
        assertEquals(order.getCustomerID(), 
                database.getAllOrderByCustomerList(order).get(1).getCustomerID());

    }

    @Test
    void getAllActiveOrderListTest() throws SQLException {

        assertEquals(false, database.getAllActiveOrderList().isEmpty());
        assertEquals(4, database.getAllActiveOrderList().size());
        
    }
    
    @Test
    void getAllCanceledOrderListTest() throws SQLException {

        assertEquals(false, database.getAllCanceledOrderList().isEmpty());
        assertEquals(1, database.getAllCanceledOrderList().size());
        
    }
    
    @Test
    void getAllDeliveredOrderListTest() throws SQLException {

        assertEquals(false, database.getAllDeliveredOrderList().isEmpty());
        assertEquals(1, database.getAllDeliveredOrderList().size());
        
    }
    
}