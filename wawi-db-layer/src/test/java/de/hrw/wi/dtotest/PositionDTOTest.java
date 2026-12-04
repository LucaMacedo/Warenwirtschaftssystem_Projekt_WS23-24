package de.hrw.wi.dtotest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;

public class PositionDTOTest {

    private static final String POSITIONID = "19052023001001001";
    private static final String ORDERID = "19052023001001";
    ProductDTO product =
            new ProductDTO("0885909560462", "Samsung BD-H5500 3D Blu-ray-Player", 4, 5);
    private static final int AMOUNT = 0;
    private static final String CANCELED = "false";

    PositionDTO positionDTO =
            new PositionDTO(POSITIONID, ORDERID, null, AMOUNT, CANCELED);

    @Test
    void getPositionIDTest() {
        positionDTO.setPositionID(POSITIONID);
        assertEquals(POSITIONID, positionDTO.getPositionID());
    }

    @Test
    void getOrderIDTest() {
        positionDTO.setOrderID(ORDERID);
        assertEquals(ORDERID, positionDTO.getOrderID());
    }

    @Test
    void getAmountTest() {
        positionDTO.setAmount(AMOUNT);
        assertEquals(AMOUNT, positionDTO.getAmount());
    }

    @Test
    void isCanceledTest() {
        positionDTO.setCanceled(CANCELED);
        assertEquals(CANCELED, positionDTO.getCanceled());
    }
}
