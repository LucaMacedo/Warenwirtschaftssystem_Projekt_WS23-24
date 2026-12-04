package de.hrw.wi.persistence_position;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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

import de.hrw.wi.databaseSetup.InitialDatabaseSetup;
import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;
import de.hrw.wi.persistence.PersistenceException;
import de.hrw.wi.persistence.dbunit.DBUnitExporter;
import de.hrw.wi.persistence_product.IProductReadDB;

class PositionWriteDBTest {

    private static final String URL         = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER        = "sa";
    private static final String PASSWORD    = "";
    private static final String UNVALID     = "Operation Failed Unvalid Object by function: ";
    private static final String ZAHL        = "001";
    private static final String POSITIONID  = "19052023001002001";
    private static final String FALSE       = "false";
    private static final String TRUE        = "true";


    static IPositionReadDB databaseRead;
    static IPositionWriteDB databaseWrite;
    static IProductReadDB productReadDB;
    IDatabaseTester testData;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        DBUnitExporter.main(null);
        databaseRead = new PositionReadDB();
        databaseWrite = new PositionWriteDB();
    }

    @BeforeEach
    void setUp() throws Exception {
        InitialDatabaseSetup.main(null);
        testData = new JdbcDatabaseTester("org.hsqldb.jdbcDriver", URL, USER, PASSWORD);
        IDataSet dataSet = new FlatXmlDataSetBuilder().build(new File("db_full_export.xml"));
        testData.setDataSet(dataSet);
        testData.onSetup();

    }

    String idOrder = "19052023001001";
    String idPosition = "19052023001002002";
    String idPosition1 = "19052023001001001"; // existiert
    String idProduct = "8806085948587";

    @Test
    void addPosition() throws Exception {

        Date date = new Date();
        @SuppressWarnings("deprecation")
        String dateID = date.toLocaleString().substring(0, 2)
                + date.toLocaleString().substring(3, 5) + date.toLocaleString().substring(6, 10);

        PositionDTO position =
                new PositionDTO(null, idOrder, new ProductDTO(idProduct, null, 0, 0), 1);

        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());

        databaseWrite.addPosition(position);
        databaseWrite.addPosition(position);
        databaseWrite.addPosition(position);

        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(9, databaseRead.getAllPositionList().size());
        assertEquals(dateID + ZAHL, databaseRead.getPositionByID(dateID + ZAHL).getPositionID());
        assertEquals(idOrder, databaseRead.getPositionByID(dateID + ZAHL).getOrderID());
        
        databaseWrite.addPosition(position);
        databaseWrite.addPosition(position);
        databaseWrite.addPosition(position);
        
        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(12, databaseRead.getAllPositionList().size());

    }

    @Test
    void addPosition1() throws Exception {

        try {
            databaseWrite.addPosition(null);

        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }

    }

    @Test
    void updatePosition() throws SQLException {

        PositionDTO position =
                new PositionDTO(idPosition, idOrder, new ProductDTO(idProduct, null, 0, 0), 2);

        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());
        assertEquals("8806084893826",
                databaseRead.getPositionByID(idPosition).getProduct().getProductID());

        databaseWrite.updatePosition(position);

        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());
        assertEquals(idProduct,
                databaseRead.getPositionByID(idPosition).getProduct().getProductID());

        assertEquals(2,
                databaseRead.getPositionByID(idPosition).getAmount());
        
        position =
                new PositionDTO(idPosition, idOrder, new ProductDTO(idProduct, null, 0, 0), 9);
        databaseWrite.updatePosition(position);
        
        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());
        assertEquals(9,
                databaseRead.getPositionByID(idPosition).getAmount());
        
    }

    @Test
    void updatePosition1() throws SQLException {
        try {
            databaseWrite.updatePosition(null);

        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }
    }

    @Test
    void removePosition() throws Exception {

        PositionDTO position = databaseRead.getPositionByID(idPosition1);

        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());

        databaseWrite.removePosition(position);

        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(5, databaseRead.getAllPositionList().size());
        
        position = databaseRead.getPositionByID(idPosition);     
        databaseWrite.removePosition(position);

        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(4, databaseRead.getAllPositionList().size());
        
    }

    @Test
    void removePosition1() throws Exception {
        try {
            databaseWrite.removePosition(null);
        } catch (PersistenceException e) {
            assertEquals(UNVALID, e.getMessage());
        }
    }

    @Test
    void existPositionID() throws Exception {

        assertEquals(true, databaseWrite.existPositionID(POSITIONID));
        assertEquals(false, databaseWrite.existPositionID("qwertzuiopasdfasd"));
        assertEquals(false, databaseWrite.existPositionID("74182023001741852"));
        assertEquals(false, databaseWrite.existPositionID("19052023001741852"));

        String id = "19052023001001999";

        assertEquals(false, databaseWrite.existPositionID(id));
        assertEquals(true, databaseWrite.existPositionID(POSITIONID));

    }

    @Test
    void existPositionID1() throws Exception {

        try {
            databaseWrite.existPositionID(null);

        } catch (PersistenceException e) {
            assertEquals("Operation Failed Unvalid ID by function: existPositionID",
                    e.getMessage());
        }

    }

    @Test
    void getUniquePositionIDTest() throws SQLException {

        List<PositionDTO> existingPositions = new ArrayList<>();

        String uniqueID = databaseWrite.getUniquePositionID();
        assertNotNull(uniqueID);
        assertFalse(uniqueID.isEmpty());
        assertFalse(isPositionIDExist(uniqueID, existingPositions));

    }

    @Test
    boolean isPositionIDExist(String positionID, List<PositionDTO> positions) throws SQLException {
        for (PositionDTO position : positions) {
            if (position.getPositionID().equals(positionID)) {
                return true;
            }
        }
        return false;
    }
    
    @Test
    void activePositionTest() throws SQLException {
        
        PositionDTO position = databaseRead.getPositionByID(idPosition1);
        assertEquals(FALSE, position.getCanceled());
        databaseWrite.inactivePosition(position);
        position = databaseRead.getPositionByID(idPosition1);
        assertEquals(TRUE, position.getCanceled());
        databaseWrite.activePosition(position);
        position = databaseRead.getPositionByID(idPosition1);
        assertEquals(FALSE, position.getCanceled());
        
    }
    
    @Test
    void inactivePositionTest() throws SQLException {
        
        PositionDTO position = databaseRead.getPositionByID(idPosition1);
        assertEquals(FALSE, position.getCanceled());
        databaseWrite.inactivePosition(position);
        position = databaseRead.getPositionByID(idPosition1);
        assertEquals(TRUE, position.getCanceled());
        databaseWrite.activePosition(position);
        position = databaseRead.getPositionByID(idPosition1);
        assertEquals(FALSE, position.getCanceled());
        
    }
    
    @Test
    void removeAllOrderPositionTest() throws SQLException {
        
        OrderDTO    order    = new OrderDTO(idOrder);

        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());

        databaseWrite.removeAllOrderPosition(order);

        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(4, databaseRead.getAllPositionList().size());
        
    }
    
    @Test
    void activeAllOrderPositionTest() throws SQLException {
        
        OrderDTO            order        = new OrderDTO(idOrder);
        List<PositionDTO>   positionList = databaseRead.getAllOrderPositionList(order);
          
        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());
        assertEquals(FALSE, positionList.get(0).getCanceled());
        assertEquals(FALSE, positionList.get(1).getCanceled());
        
        databaseWrite.inactiveAllOrderPosition(order);
        positionList = databaseRead.getAllOrderPositionList(order);
        
        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());
        assertEquals(TRUE, positionList.get(0).getCanceled());
        assertEquals(TRUE, positionList.get(1).getCanceled());
        
        databaseWrite.activeAllOrderPosition(order);
        positionList = databaseRead.getAllOrderPositionList(order);
        
        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());
        assertEquals(FALSE, positionList.get(0).getCanceled());
        assertEquals(FALSE, positionList.get(1).getCanceled());
        
    }
    
    @Test
    void inactiveAllOrderPositionTest() throws SQLException {
        
        OrderDTO            order        = new OrderDTO(idOrder);
        List<PositionDTO>   positionList = databaseRead.getAllOrderPositionList(order);
          
        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());
        assertEquals(FALSE, positionList.get(0).getCanceled());
        assertEquals(FALSE, positionList.get(1).getCanceled());
        
        databaseWrite.inactiveAllOrderPosition(order);
        positionList = databaseRead.getAllOrderPositionList(order);
        
        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());
        assertEquals(TRUE, positionList.get(0).getCanceled());
        assertEquals(TRUE, positionList.get(1).getCanceled());
        
        databaseWrite.activeAllOrderPosition(order);
        positionList = databaseRead.getAllOrderPositionList(order);
        
        assertEquals(false, databaseRead.getAllPositionList().isEmpty());
        assertEquals(6, databaseRead.getAllPositionList().size());
        assertEquals(FALSE, positionList.get(0).getCanceled());
        assertEquals(FALSE, positionList.get(1).getCanceled());
        
    } 

}
