package de.hrw.wi.order;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import de.hrw.wi.business.Customer;
import de.hrw.wi.business.Order;
import de.hrw.wi.business.Position;
import de.hrw.wi.business.Product;
import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;

public interface IOrderService {

    boolean addOrder(Order order) throws SQLException;

    /**
     * Prüft, ob die Bestelldaten aktualisiert worden sind
     * 
     * @param order
     * @return boolean true if Order could be updated
     * @throws SQLException
     */
    boolean updateOrder(Order order) throws SQLException;

    /**
     * Prüft, ob die Bestelldaten aktualisiert worden sind
     * 
     * @param order
     * @return boolean true if Order could be updated
     * @throws SQLException
     */
    boolean deleteOrder(Order order) throws SQLException;

    List<Order> getAllOrderByCustomerList(Customer customer) throws SQLException;
    
    List<Order> getAllOrderByProduct(Product product) throws SQLException;

    /*
     * Gibt alle Bestellungen zu einem Datum
     * 
     * @throws SQLException
     */    
    List<Order> getAllOrderByDate(Date date) throws SQLException;
    
    boolean cancelOrder(Order order, String reason) throws SQLException;
    
    boolean deliveredOrder(Order order) throws SQLException;
    
    List<Order> canceledOrders() throws SQLException;
    
    List<Order> customerHistory(Customer customer) throws SQLException;
    
    Order generateOrder(OrderDTO orderDTO);
    
    Position generatePosition(PositionDTO positionDTO);
    
    Product generateProduct(ProductDTO productDTO);
    
}
