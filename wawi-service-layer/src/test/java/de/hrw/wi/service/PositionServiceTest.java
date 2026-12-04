package de.hrw.wi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import java.sql.SQLException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import de.hrw.wi.business.Position;
import de.hrw.wi.business.Product;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;
import de.hrw.wi.persistence_position.IPositionReadDB;
import de.hrw.wi.persistence_position.IPositionWriteDB;
import de.hrw.wi.position.IPositionService;
import de.hrw.wi.position.PositionService;

class PositionServiceTest {

    private IPositionReadDB positionRead;
    private IPositionWriteDB positionWrite;
    private IPositionService positionService;

    private static final String POSITIONID = "19052023001001001";
    private static final String POSITIONID1 = "19052023001";
    private static final String ORDERID = "19052023001001";
    private static final int AMOUNT = 1;
    private static final String CANCELED = "false";
    private static final String PRODUCTID = "0885909560462";
    private static final String DESCRIPTION = "PiPaPo";
    private static final int PRICEEURO = 1;
    private static final int PRICECENT = 2;
    private static final String PRODUCTNAME = "Apple";
    private static final int SIZE = 3;

    Product product = new Product(PRODUCTNAME, PRODUCTID, SIZE, PRICEEURO, PRICECENT);
    Position positionMock = new Position(POSITIONID, ORDERID, product, AMOUNT, CANCELED);
    Position positionMock1 = new Position(POSITIONID1, ORDERID, product, AMOUNT, CANCELED);
    ProductDTO productDTO = new ProductDTO(PRODUCTID, DESCRIPTION, PRICEEURO, PRICECENT);

    @BeforeEach
    public void setup() throws Exception {

        positionRead = Mockito.mock(IPositionReadDB.class);
        positionWrite = Mockito.mock(IPositionWriteDB.class);
        when(positionWrite.addPosition(any(PositionDTO.class))).thenReturn(POSITIONID);
        when(positionWrite.updatePosition(any(PositionDTO.class))).thenReturn(POSITIONID);
        when(positionWrite.removePosition(any(PositionDTO.class))).thenReturn(POSITIONID);
        positionService = new PositionService(positionRead, positionWrite);

    }

    @Test
    void addPositionTest() throws SQLException {
        assertEquals(true, positionService.addPosition(positionMock1));
        assertEquals(false, positionService.addPosition(null));
    }

    @Test
    void updatePositionTest() throws SQLException {
        assertEquals(true, positionService.updatePosition(positionMock));
        assertEquals(false, positionService.updatePosition(null));
    }

    @Test
    void deletePositionTest() throws SQLException {
        assertEquals(true, positionService.deletePosition(positionMock));
        assertEquals(false, positionService.deletePosition(null));
    }

    @Test
    void getPositionByOrderIDTest() throws SQLException {
//        assertEquals(true, positionService.getPositionByOrderID(ORDERID));
//        assertEquals(false, positionService.getPositionByOrderID(null));
    }

    @Test
    void getPositionByPositionIDTest() throws SQLException {
//        assertEquals(true, positionService.getPositionByPositionID(POSITIONID));
//        assertEquals(false, positionService.getPositionByPositionID(null));
    }
}
