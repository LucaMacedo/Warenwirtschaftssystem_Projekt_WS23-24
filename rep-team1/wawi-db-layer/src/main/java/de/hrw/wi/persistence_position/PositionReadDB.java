package de.hrw.wi.persistence_position;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;
import de.hrw.wi.persistence.RealDatabase;
import de.hrw.wi.persistence_product.IProductReadDB;
import de.hrw.wi.persistence_product.ProductReadDB;

public class PositionReadDB extends RealDatabase implements IPositionReadDB {

    private static final String URL         = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER        = "sa";
    private static final String PASSWORD    = "";
    private static final String SELECT      = "SELECT * FROM POSITION";
  //private static final String NO_DATA     = "No Data by the Query:";
    
    IProductReadDB databaseProductRead;
    
    public PositionReadDB() {
        this.databaseProductRead = new ProductReadDB();
    }

    @Override
    public PositionDTO getPositionByID(String id) throws SQLException {
        
        if (id != null && !id.equals("")) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement =
                    connection.prepareStatement(SELECT + " WHERE positionId = ?");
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
                    
                    PositionDTO position = new PositionDTO(result.getString(1),
                                                           result.getString(2),
                                                           databaseProductRead
                                                           .getProductByID(result.getString(3)),
                                                           result.getInt(4),
                                                           result.getString(5));
                    
                    return position;
                    
                }
            }
        }

        return null;
        
    }

    @Override
    public List<PositionDTO> getAllPositionList() throws SQLException {
        
        Connection connection           = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement statement     = connection.prepareStatement(SELECT);
        ResultSet result                = statement.executeQuery();
        List<PositionDTO> positionList  = new ArrayList<PositionDTO>();

        if (!result.isBeforeFirst()) {
            /*
            System.out.println(NO_DATA
                    + statement.toString()
                    + " by function "
                    + "getAllCustomerList");
            */
            return positionList;
        } else {
            while (result.next()) {
                
                PositionDTO position = new PositionDTO(result.getString(1),
                                                       result.getString(2),
                                                       databaseProductRead
                                                       .getProductByID(result.getString(3)),
                                                       result.getInt(4),
                                                       result.getString(5));
                positionList.add(position);   
                
            }
            return positionList;
        }
        
    }

    @Override
    public List<PositionDTO> getAllOrderPositionList(OrderDTO order) throws SQLException {
        
        List<PositionDTO> positionList  = new ArrayList<PositionDTO>();
        
        if (order != null && order.getOrderID() != null && !order.getOrderID().equals("")) {
            
            Connection connection           = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement     = connection.prepareStatement(
                    SELECT + " WHERE orders = ?");
            statement.setString(1, order.getOrderID());
            ResultSet result                = statement.executeQuery();
            
            if (!result.isBeforeFirst()) {
                /*
                System.out.println(NO_DATA
                        + statement.toString()
                        + " by function "
                        + "getAllCustomerList");
                */
                return positionList;
            } else {
                while (result.next()) {
                    PositionDTO position = new PositionDTO(result.getString(1),
                                                           result.getString(2),
                                                           databaseProductRead
                                                           .getProductByID(result.getString(3)),
                                                           result.getInt(4),
                                                           result.getString(5));

                    positionList.add(position);   
                    
                }
               
            }
            
        }
        
        return positionList;
        
    }

    @Override
    public List<PositionDTO> getALLProductPositionList(ProductDTO product) throws SQLException {
        
        List<PositionDTO> positionList  = new ArrayList<PositionDTO>();
        
        if (product != null
            && product.getProductID() != null
            && !product.getProductID().equals("")
        ) {
            
            Connection connection           = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement     = connection.prepareStatement(
                    SELECT + " WHERE product = ?");
            statement.setString(1, product.getProductID());
            ResultSet result                = statement.executeQuery();
            
            if (!result.isBeforeFirst()) {
                /*
                System.out.println(NO_DATA
                        + statement.toString()
                        + " by function "
                        + "getAllCustomerList");
                */
                return positionList;
            } else {
                while (result.next()) {
                    PositionDTO position = new PositionDTO(result.getString(1),
                                                           result.getString(2),
                                                           databaseProductRead
                                                           .getProductByID(result.getString(3)),
                                                           result.getInt(4),
                                                           result.getString(5));

                    positionList.add(position);   
                    
                }
               
            }
            
        }
        
        return positionList;
        
    }

    @Override
    public boolean existPositionByID(String id) throws SQLException {
        if (id != null && !id.equals("")) {
            PositionDTO customer = getPositionByID(id);
            if (customer != null) {
                return true;
            }
        }
        return false;    
    }

    @Override
    public boolean existPositionsInOrder(OrderDTO order) throws SQLException {
        
        List<PositionDTO> list = getAllOrderPositionList(order);
        
        if (list.size() > 0) {
            return true;
        }
        
        return false;
        
    }
    
}
