package de.hrw.wi.persistence_position;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.SQLException;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.ProductDTO;
import de.hrw.wi.persistence.dbunit.DBUnitExporter;


class PositionReadDBTest {

    static IPositionReadDB database;
    
    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        DBUnitExporter.main(null);
        database = new PositionReadDB();
    }
    
    String idPosition   = "19052023001001001";
    String idOrder      = "19052023001001";
    String idProduct    = "8806085948587";

    @Test
    void getAddressByIDTest() throws SQLException {
        

        
        assertEquals(idPosition, database.getPositionByID(idPosition).getPositionID());
        assertEquals(idOrder,    database.getPositionByID(idPosition).getOrderID());
        assertEquals(idProduct,  database.getPositionByID(idPosition).getProduct().getProductID());
        assertEquals(null,       database.getPositionByID("efwlkmefkl"));
        
    }
    
    @Test
    void getAllPositionsListTest() throws SQLException {
        
        assertEquals(false, database.getAllPositionList().isEmpty());
        assertEquals(6, database.getAllPositionList().size());
        
    }
    
    @Test
    void getALLProductPositionList() throws SQLException {
        
        ProductDTO  product      = new ProductDTO(idProduct, "", 0, 0);
        
        assertEquals(false, database.getALLProductPositionList(product).isEmpty());
        assertEquals(2, database.getALLProductPositionList(product).size());
        
    }
    
    @Test
    void getAllOrderPositionList() throws SQLException {
        
        OrderDTO order = new OrderDTO(idOrder);
        
        assertEquals(false, database.getAllOrderPositionList(order).isEmpty());
        assertEquals(2, database.getAllOrderPositionList(order).size());
        
    }

}
