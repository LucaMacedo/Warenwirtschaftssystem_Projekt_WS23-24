package de.hrw.wi.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.SQLException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import de.hrw.wi.business.Position;
import de.hrw.wi.business.Product;
import de.hrw.wi.databaseSetup.InitialDatabaseSetup;
import de.hrw.wi.persistence_position.PositionReadDB;
import de.hrw.wi.persistence_position.PositionWriteDB;
import de.hrw.wi.position.IPositionService;
import de.hrw.wi.position.PositionService;

class PositionServiceIntegrationTest {

    private IPositionService positionService;
    Position emptyPosition = new Position();

    @BeforeEach
    void setUp() throws Exception {
        InitialDatabaseSetup.main(null);
        positionService = new PositionService(new PositionReadDB(), new PositionWriteDB());
    }

    private static final String POSITIONID = "19052023003"; 
    private static final String ORDERID = "19052023001001";
    private static final int AMOUNT = 2;
    private static final String CANCELED = "false";

    private static final String PRODUCTNAME = "Apple";
    private static final String PRODUCTCODE = "0885909560462";
    private static final int SIZE = 3;
    private static final int PRICEEURO = 4;
    private static final int PRICECENT = 5;

    Product product = new Product(PRODUCTNAME, PRODUCTCODE, SIZE, PRICEEURO, PRICECENT);

    Position position = new Position(POSITIONID, ORDERID, product, AMOUNT, CANCELED);
    

    @Test
    void addPositionTest() throws SQLException {
        assertEquals(true, positionService.addPosition(position));
        assertEquals(false, positionService.addPosition(null));
    }

    @Test
    void updatePositionTest() throws SQLException {
        // assertEquals(true, positionService.updatePosition(position));
        // assertEquals(false, positionService.updatePosition(null));
    }

    @Test
    void deletePositionTest() throws SQLException {
        // assertEquals(true, positionService.deletePosition(position));
        // assertEquals(false, positionService.deletePosition(null));

    }

    @Test
    void getPositionByPositionIDTest() throws SQLException {
        // assertEquals(true, positionService.getPositionByPositionID(POSITIONID));
        // assertEquals(false, positionService.getPositionByPositionID(null));

    }

    @Test
    void getPositionByOrderIDTest() throws SQLException {
        // assertEquals(true, positionService.getPositionByOrderID(ORDERID));
        // assertEquals(false, positionService.getPositionByOrderID());

    }

}
