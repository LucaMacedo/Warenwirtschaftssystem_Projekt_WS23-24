package de.hrw.wi.orderTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import de.hrw.wi.business.Position;


public class PositionTest {
    
    private static final String POSITIONID          = "30082023002";
    private static final String POSITION_ORDERID    = "30082023001";
    private static final int POSITION_AMOUNT        = 4;
    private static final String POSITION_CANCELED   = "true";
    private Position position;
    
    @BeforeEach
    public void setUp() {
        position = new Position();
    }
    
    @Test
    public void testPositionID() {
        position.setPositionID(POSITIONID);
        assertEquals(POSITIONID, position.getPositionID());
    }
    
    @Test
    public void testOrderID() {
        position.setOrderID(POSITION_ORDERID);
        assertEquals(POSITION_ORDERID, position.getOrderID());
    }
    
    @Test
    public void testAmount() {
        position.setAmount(POSITION_AMOUNT);
        assertEquals(POSITION_AMOUNT, position.getAmount());
    }
    
    @Test
    public void testCanceled() {
        position.setCanceled(POSITION_CANCELED);
        assertEquals(POSITION_CANCELED, position.getCanceled());
    }
    
    @Test
    public void generateOrderDTO() {
        //assertEquals(position.getPositionID(), position.generateDTO().getPositionID());
        //assertEquals(position.getOrderID(), position.generateDTO().getOrderID());
        //assertEquals(position.getAmount(), position.generateDTO().getAmount());
    }
       
}
