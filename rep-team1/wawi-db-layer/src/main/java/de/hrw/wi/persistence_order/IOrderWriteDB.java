package de.hrw.wi.persistence_order;

import java.sql.SQLException;

import de.hrw.wi.dto.CustomerDTO;
import de.hrw.wi.dto.OrderDTO;

public interface IOrderWriteDB {

    String addOrder(OrderDTO order) throws SQLException;                                //
    
    String updateOrder(OrderDTO order) throws SQLException;                             //
    
    String deleteOrder(OrderDTO order) throws SQLException;                             //
    
    boolean cancelOrder(OrderDTO order) throws SQLException;                            //
    
    boolean activateOrder(OrderDTO order) throws SQLException;                          //

    boolean deleteAllOrdersWithCustomerID(CustomerDTO customer) throws SQLException;    //
    
    boolean canceledAllOrdersWithCustomerID(CustomerDTO customer) throws SQLException;
    
    boolean deliverOrder(OrderDTO order) throws SQLException;                           //
    
    boolean existOrderID(String id) throws SQLException;                                //
    
}
