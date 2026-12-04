package de.hrw.wi.dtotest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;

public class OrderDTOTest {

    private final static String ORDERID = "19052023001002";
    private final static String CUSTOMERID = "19052023001";
    private final static String DATE = "10.05.2023";
    private final static String TIMESTAMP = "10:12:43";
    private final static int VALUEEURO = 1;
    private final static int VALUECENT = 2;
    private final static List<PositionDTO> POSITIONS = new ArrayList<PositionDTO>();

    private final static String TRUE  = "true";

    OrderDTO orderDTO =
            new OrderDTO(ORDERID, CUSTOMERID, DATE, TIMESTAMP, VALUEEURO, VALUECENT, POSITIONS);

    @BeforeEach
    void before() {
        POSITIONS.add(new PositionDTO("10.10.95", "001", new ProductDTO("004", "007", 10, 20), 5));
        POSITIONS.add(new PositionDTO("10.10.96", "002", new ProductDTO("005", "008", 10, 25), 3));
        POSITIONS.add(new PositionDTO("10.10.97", "003", new ProductDTO("006", "009", 10, 10), 7));
    }
    
    @Test
    void getOrderIDTest() {
        assertEquals(ORDERID, orderDTO.getOrderID());
    }
    
    @Test
    void getCustomerIDTest() {
        orderDTO.setCustomerID(CUSTOMERID);
        assertEquals(CUSTOMERID, orderDTO.getCustomerID());
        orderDTO.setCustomerID(null);
        assertEquals(null, orderDTO.getCustomerID());
    }
    
    @Test
    void setCustomerIDTest() {
        orderDTO.setCustomerID(CUSTOMERID);
        assertEquals(CUSTOMERID, orderDTO.getCustomerID());
    }
    
    @Test
    void getAmountTest() {
        orderDTO.setDate(DATE);
        assertEquals(DATE, orderDTO.getDate());
    }
    
    @Test
    void setAmountTest() {
        orderDTO.setDate(DATE);
        assertEquals(DATE, orderDTO.getDate());
    }
    
    @Test
    void getTimestampTest() {
        orderDTO.setTimeStamp(TIMESTAMP);
        assertEquals(TIMESTAMP, orderDTO.getTimeStamp());
    }
    
    @Test
    void setTimestampTest() {
        orderDTO.setTimeStamp(TIMESTAMP);
        assertEquals(TIMESTAMP, orderDTO.getTimeStamp());
    }
    
    @Test
    void getValueEuroTest() {
        assertEquals(152, orderDTO.getValueEuro());
    }
    
    @Test
    void getValueCentTest() {
        assertEquals(30, orderDTO.getValueCent());
    }
    
    @Test
    void getPositionTest() {
        orderDTO.setPositions(POSITIONS);
        assertEquals(POSITIONS, orderDTO.getPositions());
    }
    
    @Test
    void setPositionTest() {
        orderDTO.setPositions(POSITIONS);
        assertEquals(POSITIONS, orderDTO.getPositions());
    }
    
    @Test
    void getCanceledTest() {
        orderDTO.setCanceled(TRUE);
        assertEquals(TRUE, orderDTO.getCanceled());
    }
    
    @Test
    void setCanceledTest() {
        orderDTO.setCanceled(TRUE);
        assertEquals(TRUE, orderDTO.getCanceled());
    }
    
    @Test
    void getDeliveredTest() {
        orderDTO.setDelivered(TRUE);
        assertEquals(TRUE, orderDTO.getDelivered());
    }
    
    @Test
    void setDeliveredTest() {
        orderDTO.setDelivered(TRUE);
        assertEquals(TRUE, orderDTO.getDelivered());
    }

}
