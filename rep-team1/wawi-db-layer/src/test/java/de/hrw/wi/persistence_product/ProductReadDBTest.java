
package de.hrw.wi.persistence_product;



import java.sql.SQLException;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import de.hrw.wi.persistence.dbunit.DBUnitExporter;

public class ProductReadDBTest {

    static IProductReadDB database;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        DBUnitExporter.main(null);
        database = new ProductReadDB();
    }

    @Test
    void getProductByIDTest() throws SQLException {

        String id = "8806085948587";
        String describtion = "Samsung BD-H5500 3D Blu-ray-Player";
        int euro = 55;
        int cent = 45;

        assertEquals(id, database.getProductByID(id).getProductID());
        assertEquals(describtion, database.getProductByID(id).getDescription());
        assertEquals(euro, database.getProductByID(id).getPriceEuro());
        assertEquals(cent, database.getProductByID(id).getPriceCent());
        assertEquals(null, database.getProductByID("wekkemfekmfk"));

    }

}