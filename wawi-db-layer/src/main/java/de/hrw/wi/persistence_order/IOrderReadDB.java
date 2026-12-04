
package de.hrw.wi.persistence_order;

import java.sql.SQLException;
import java.util.List;

import de.hrw.wi.dto.CustomerDTO;
import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.ProductDTO;

public interface IOrderReadDB {
    
    OrderDTO getOrderByID(String id) throws SQLException;

    List<OrderDTO> getAllOrderList() throws SQLException;
    
    List<OrderDTO> getAllActiveOrderList() throws SQLException;
    
    List<OrderDTO> getAllCanceledOrderList() throws SQLException;
    
    List<OrderDTO> getAllDeliveredOrderList() throws SQLException;
    
    List<OrderDTO> getAllOrderByDateList(OrderDTO order) throws SQLException;
    
    List<OrderDTO> getAllOrderByProductList(ProductDTO product) throws SQLException;
    
    List<OrderDTO> getAllOrderByCustomerList(OrderDTO order) throws SQLException;
    
    List<OrderDTO> getAllOrderByCustomerList(CustomerDTO customer) throws SQLException;
    
}
