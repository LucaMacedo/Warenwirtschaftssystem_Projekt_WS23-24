package de.hrw.wi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import de.hrw.wi.business.Address;
import de.hrw.wi.business.Contact;
import de.hrw.wi.business.Customer;
import de.hrw.wi.business.Order;
import de.hrw.wi.business.Position;
import de.hrw.wi.business.Product;
import de.hrw.wi.databaseSetup.InitialDatabaseSetup;
import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.order.IOrderService;
import de.hrw.wi.order.OrderService;
import de.hrw.wi.persistence_order.IOrderReadDB;
import de.hrw.wi.persistence_order.OrderReadDB;
import de.hrw.wi.persistence_order.OrderWriteDB;

class OrderServiceIntegrationTest {

    private IOrderService   orderService;
    private IOrderReadDB    orderRead;
    static List<Position> positions = new ArrayList<Position>();

    private static final String ORDERID = "19052023001001";
    private static final String CUSTOMERID = "19052023001";
    private static final String DATE = "21.06.2023";
    private static final String TIMESTAMP = "16:00:00";
    private static final int VALUEEURO = 1;
    private static final int VALUECENT = 8;

    private static final String CUSTOMERPRENAME = "Regina";
    private static final String CUSTOMERLASTNAME = "Stelzhammer";
    private static final String GENDER = "female";
    private static final String CUSTOMERBIRTHDAY = "21.02.1966";

    private static final String PRODUCTNAME = "Apple";
    private static final String PRODUCTCODE = "0885909560462";
    private static final int SIZE = 3;
    private static final int PRICEEURO = 4;
    private static final int PRICECENT = 5;
    private static final String FALSE   = "false";
    //private static final String TRUE    = "true";

    Product product = new Product(PRODUCTNAME, PRODUCTCODE, SIZE, PRICEEURO, PRICECENT);

    private Order order = // das gleiche für Product erstellen Lulu
            new Order(ORDERID, CUSTOMERID, DATE, TIMESTAMP, VALUEEURO, VALUECENT, positions);

    private static final Address ADRESSE = new Address("08062023001", "Aisteg Straße",
            "Erster Stock 1a", "26", "Kressbronn", "Germany", "88048");

    private static final Contact CONTACT = new Contact("regina@gmail.de", "017615975378");

    private Customer customer = new Customer(CUSTOMERID, CUSTOMERPRENAME, CUSTOMERLASTNAME, GENDER,
            CUSTOMERBIRTHDAY, ADRESSE, CONTACT);

    @BeforeEach
    void setUp() throws Exception {
        InitialDatabaseSetup.main(null);
        orderService = new OrderService(new OrderReadDB(), new OrderWriteDB());
        orderRead    = new OrderReadDB();
    }

    @Test
    void addOrderTest() throws SQLException {
        assertEquals(true, orderService.addOrder(order));
        assertEquals(false, orderService.addOrder(null));

    }

    @Test
    void updateOrderTest() throws SQLException {
        assertEquals(true, orderService.updateOrder(order));
        assertEquals(false, orderService.updateOrder(null));
    }

    @Test
    void deleteOrderTest() throws SQLException {

        assertEquals(true,  orderService.deleteOrder(order));
        assertEquals(false, orderService.deleteOrder(null));

    }
     
    @Test

    void getAllOrderByCustomerIDTest() throws SQLException {

        List<Order> order1 = orderService.getAllOrderByCustomerList(customer);
        assertEquals(2, order1.size());
        assertEquals(false, order1.isEmpty());
        assertEquals(CUSTOMERID, order1.get(1).getCustomerID());
        
    }

    @SuppressWarnings("deprecation")
    @Test
    public void testGetOrderByDate() throws SQLException {

        List<Order> order4 = orderService.getAllOrderByDate(new Date(2023, 6, 21));
        order4.add(order);

        assertEquals(1, order4.size());
        assertEquals(false, order4.isEmpty());
        assertEquals(DATE, order.getDate());
    }

    @Test
    void getAllOrderByProductTest() throws SQLException {

        List<Order> order2 = orderService.getAllOrderByProduct(product);

        assertEquals(1, order2.size());
        assertEquals(false, order2.isEmpty());
        assertEquals(PRODUCTCODE, product.getProductCode());
    }
    
    @Test
    void cancelOrderTest() throws SQLException {
        
        List<OrderDTO> activeOrderList      = orderRead.getAllActiveOrderList();
        List<OrderDTO> canceledOrderList    = orderRead.getAllCanceledOrderList(); 
        
        assertEquals(false, activeOrderList.isEmpty());
        assertEquals(4,     activeOrderList.size());
        assertEquals(false, canceledOrderList.isEmpty());
        assertEquals(1,     canceledOrderList.size());
        assertEquals(FALSE, activeOrderList.get(0).getCanceled());
        assertEquals(FALSE, activeOrderList.get(1).getCanceled());
        assertEquals(FALSE, activeOrderList.get(2).getCanceled());
        
        assertEquals(
                true, orderService.cancelOrder(orderService.generateOrder(activeOrderList.get(0)),
                        "Lieferdatum überschritten"));
        assertEquals(
                true, orderService.cancelOrder(orderService.generateOrder(activeOrderList.get(1)),
                        "Fehler in der Bestellung"));
        assertEquals(
                true, orderService.cancelOrder(orderService.generateOrder(activeOrderList.get(2)),
                        "Falsche Lieferadresse"));
        
        activeOrderList      = orderRead.getAllActiveOrderList();
        canceledOrderList    = orderRead.getAllCanceledOrderList(); 
        
        assertEquals(false, activeOrderList.isEmpty());
        assertEquals(1,     activeOrderList.size());
        assertEquals(false, canceledOrderList.isEmpty());
        assertEquals(4,     canceledOrderList.size());

    }
    
    @Test
    void canceledOrderListTest() throws SQLException {
        
        assertEquals(false, orderService.canceledOrders().isEmpty());
        assertEquals(1, orderService.canceledOrders().size());

    }
    
}
