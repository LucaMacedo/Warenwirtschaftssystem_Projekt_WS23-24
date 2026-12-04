package de.hrw.wi.orderTest;

import de.hrw.wi.business.Order;
import de.hrw.wi.business.Position;
import de.hrw.wi.business.Product;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OrderTest {

    private static final String CUSTOMERID      = "30082023001";
    private static final String ORDERDATE       = "31082023";
    private static final String ORDERTIMESTAMP  = "31.08.2023";
    private static final int VALUEEURO          = 3;
    private static final int VALUECENT          = 30;
    private List<Position> orderPositions       = new ArrayList<Position>();
    
    Position p1 = new Position("posiID", "orderiID", 
            new Product("id", "description1", 2, 1, 2), 3, "true");
    
    Position p2 = new Position("posID", "orderID", 
            new Product("id1", "description", 2, 2, 2), 3, "false");
   
    private Order order;

    @BeforeEach
    public void setUp() {
        order = new Order();
    }
    
    @Test
    public void orderCustomerID() {
        order.setCustomerID(CUSTOMERID);
        assertEquals(CUSTOMERID, order.getCustomerID());
    }
    
    @Test
    public void orderDate() {
        order.setDate(ORDERDATE);
        assertEquals(ORDERDATE, order.getDate());
    }
    
    @Test
    public void orderTimestamp() {
        order.setTimeStamp(ORDERTIMESTAMP);
        assertEquals(ORDERTIMESTAMP, order.getTimeStamp());
    }
    
    @Test
    public void orderList() {
        orderPositions.add(p1);
        assertEquals(p1.getPositionID(), orderPositions.get(0).getPositionID());
    }
    
    @Test
    public void orderValueEuro() {
        order.setValueEuro(VALUEEURO);
        assertEquals(VALUEEURO, order.getValueEuro());
    }
    
    @Test
    public void orderValueCent() {
        order.setValueCent(VALUECENT);
        assertEquals(VALUECENT, order.getValueCent());
    }
    
    @Test
    public void generateOrderDTO() {
        assertEquals(order.getOrderID(), order.generateDTO().getOrderID());
        assertEquals(order.getCustomerID(), order.generateDTO().getCustomerID());
        assertEquals(order.getCanceled(), order.generateDTO().getCanceled());
    }

}
