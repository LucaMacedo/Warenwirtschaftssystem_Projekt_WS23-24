package de.hrw.wi.persistence_product;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import de.hrw.wi.dto.ProductDTO;
import de.hrw.wi.persistence.RealDatabase;

public class ProductReadDB extends RealDatabase implements IProductReadDB {

    private static final String URL         = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER        = "sa";
    private static final String PASSWORD    = "";
    private static final String SELECT      = "SELECT * FROM PRODUCTS";
  //private static final String NO_DATA     = "No Data by the Query:";
    
    @Override
    public ProductDTO getProductByID(String id) throws SQLException {
        
        if (id != null && !id.equals("")) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement =
                    connection.prepareStatement(SELECT + " WHERE articleCode = ?");
            statement.setString(1, id);

            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                System.out.println(NO_DATA
                        + statement.toString()
                        + " by function getAddressByID");
                */
                System.out.print("");
            } else {
                while (result.next()) {
                    
                    ProductDTO resultProduct = new ProductDTO(result.getString(1),
                                                              result.getString(2),
                                                              result.getInt(3),
                                                              result.getInt(4));
                    
                    return resultProduct;
                    
                }
            }
        }
        
        return null;
        
    }

}
