package de.hrw.wi.persistence_order;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import de.hrw.wi.dto.CustomerDTO;
import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.persistence.PersistenceException;
import de.hrw.wi.persistence.RealDatabase;
import de.hrw.wi.persistence_customer.CustomerReadDB;
import de.hrw.wi.persistence_customer.ICustomerReadDB;
import de.hrw.wi.persistence_position.IPositionReadDB;
import de.hrw.wi.persistence_position.IPositionWriteDB;
import de.hrw.wi.persistence_position.PositionReadDB;
import de.hrw.wi.persistence_position.PositionWriteDB;

public class OrderWriteDB extends RealDatabase implements IOrderWriteDB {

    private static final String URL         = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER        = "sa";
    private static final String PASSWORD    = "";
    
    private static final String UNVALID_OBJECT    = "Operation Failed Unvalid Object by function: ";
    private static final String UNVALID_ID        = "Operation Failed Unvalid ID by function: ";
    private static final String UNVALID_CUSTOMER  = "Operation Failed Unvalid Customer";
    private static final String UNVALID_REASON    = "Operation Failed Unvalid Reason";
    private static final String ADD_FAIL          = "Add Order failed";
    private static final String ADD_FAIL_WRONG_ID = "Cannot Add Order: This ID is not allowed";
    private static final String UPDATE_FAIL       = "Update Order failed";
    private static final String REMOVE_FAIL       = "Remove Order failed";
    private static final String FALSE             = "false";
    private static final String TRUE              = "true";
    
    IOrderReadDB        orderRead;
    ICustomerReadDB     customerRead;
    IPositionReadDB     positionRead;
    IPositionWriteDB    positionWrite;
    
    public OrderWriteDB() {
        orderRead       = new OrderReadDB();
        customerRead    = new CustomerReadDB();
        positionRead    = new PositionReadDB();
        positionWrite   = new PositionWriteDB();
    }
    
    public String addOrder(OrderDTO order) throws SQLException {
        
        if (order != null) {
            
            Connection connection    = DriverManager.getConnection(URL, USER, PASSWORD);
            String query = "INSERT INTO ORDERS VALUES("
                    + "?, ?, ?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement statement = connection.prepareStatement(query);
            String id = null;

            if (order.getOrderID() != null && !order.getOrderID().equals("")) {
                if (!existOrderID(order.getOrderID())) {
                    id = order.getOrderID();
                } else {
                    id = getUniqueOrderID();
                    //System.out.println("Order ID alredy exist a new Id was generated: " + id);
                }
            } else if (order.getOrderID() == null || order.getOrderID().equals("")) {
                id = getUniqueOrderID();
            } else {
                throw new PersistenceException(ADD_FAIL_WRONG_ID);
            }
            
            Date    date  = new Date();
            String  dot   = ".";
            @SuppressWarnings("deprecation")
            String orderDate = date.toLocaleString().substring(0, 2) + dot
                             + date.toLocaleString().substring(3, 5) + dot
                             + date.toLocaleString().substring(6, 10);
            
            statement.setString(1, id);
            statement.setString(2, order.getCustomerID());
            statement.setString(3, orderDate);
            statement.setString(4, order.getTimeStamp());
            statement.setInt(5,    order.getValueEuro());
            statement.setInt(6,    order.getValueCent());
            statement.setString(7, FALSE);
            statement.setString(8, "-");
            statement.setString(9, FALSE);
            
            int response = executePreparedStatementsUpdate(connection, Arrays.asList(statement));
            
            safeClose(connection);
            
            if (response == 0) {
                throw new PersistenceException(ADD_FAIL);
            } else {
                return id;
            }
            
        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }

    @Override
    public String updateOrder(OrderDTO order) throws SQLException {
       
        if (order != null) {
            
            if (order.getOrderID() != null && !order.getOrderID().equals("")) {
                
                if (!existOrderID(order.getOrderID())) {                    
                    return addOrder(order);
                } else {
                    
                    if (customerRead.existCustomerByID(order.getCustomerID())) {
                        
                        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                        String query = "UPDATE ORDERS SET"
                                        + " customer = ?,"
                                        + " date = ?,"
                                        + " timestamp = ?,"
                                        + " euro = ?,"
                                        + " cent = ?"
                                        + " WHERE orderId = ?";
                        
                        PreparedStatement statement = connection.prepareStatement(query);
          
                        statement.setString(1, order.getCustomerID());
                        statement.setString(2, order.getDate());
                        statement.setString(3, order.getTimeStamp());
                        statement.setInt(4, order.getValueEuro());
                        statement.setInt(5, order.getValueCent());
                        statement.setString(6, order.getOrderID());
                        
                        int response = executePreparedStatementsUpdate(
                                connection, Arrays.asList(statement));
                        
                        safeClose(connection);
                        
                        if (response == 0) {
                            throw new PersistenceException(UPDATE_FAIL);
                        } else {
                            return order.getOrderID();
                        }
                        
                    }
                }
            
            } else {
                throw new PersistenceException(UNVALID_ID + "updateOrder");
            }
            
        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
        return null;
        
    }

    @Override
    public String deleteOrder(OrderDTO order) throws SQLException {
        
        if (order != null && order.getOrderID() != null) {
            
            if (order.getCustomerID() != null && !order.getCustomerID().equals("")) {
                
                if (customerRead.existCustomerByID(order.getCustomerID())) {
                    
                    if (positionRead.existPositionsInOrder(order)) {
                        positionWrite.removeAllOrderPosition(order);
                    }

                    Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                    String query = "DELETE FROM ORDERS WHERE orderId = ?";
                    PreparedStatement statement = connection.prepareStatement(query);
                    statement.setString(1, order.getOrderID());
                    
                    int response = executePreparedStatementsUpdate(
                            connection, Arrays.asList(statement));
                    
                    safeClose(connection);
                    
                    if (response == 0) {
                        throw new PersistenceException(REMOVE_FAIL);
                    } else {
                        return order.getOrderID();
                    }
                    
                }
            
            } else {
                throw new PersistenceException(UNVALID_ID + "deleate Order");
            }
            
        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
        return null;
        
    }

    @Override
    public boolean deleteAllOrdersWithCustomerID(CustomerDTO customer) throws SQLException {
        
        List<OrderDTO> orderList = orderRead.getAllOrderByCustomerList(customer);
        
        for (Iterator<OrderDTO> iterator = orderList.iterator(); iterator.hasNext();) {
            OrderDTO orderDTO = (OrderDTO) iterator.next();
            deleteOrder(orderDTO);
        }
        
        return true;
        
    }
    
    @Override
    public boolean canceledAllOrdersWithCustomerID(CustomerDTO customer) throws SQLException {
        
        if (customer != null) {
            
            if (customer.getCustomerID() != null && !customer.getCustomerID().equals("")) {
                
                Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                String query = "UPDATE "
                        + "ORDERS SET"
                        + " canceled = ?, reason = ?"
                        + " WHERE "
                        + "customer = ?";
                PreparedStatement statement = connection.prepareStatement(query);
                statement.setString(1, FALSE);
                statement.setString(2, "Customer inactive");
                statement.setString(3, customer.getCustomerID());
                
                int response = executePreparedStatementsUpdate(
                        connection, Arrays.asList(statement));
                
                safeClose(connection);
                
                if (response == 0) {
                    throw new PersistenceException(REMOVE_FAIL);
                } else {
                    return true;
                }
            
            } else {
                throw new PersistenceException(UNVALID_ID + "canceledAllOrdersWithCustomerID");
            }
            
        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }
    
    private String getUniqueOrderID() throws SQLException {
        
        List<OrderDTO> orderList = orderRead.getAllOrderList();
        
        Date    date  = new Date();
        @SuppressWarnings("deprecation")
        String dateID = date.toLocaleString().substring(0, 2)
                      + date.toLocaleString().substring(3, 5)
                      + date.toLocaleString().substring(6, 10);
        
        if (orderList.size() > 0) {
            
            String  id;
            boolean exist = false;
            
            for (int i = 1; i < 1000; i++) {
                
                if (i > 99) {
                    id = dateID + Integer.toString(i);
                } else if (i > 9) {
                    id = dateID + "0" + Integer.toString(i);
                } else {
                    id = dateID + "00" + Integer.toString(i);
                }
                
                exist = false;
                
                for (Iterator<OrderDTO> iterator = orderList.iterator();
                        iterator.hasNext();) {
                    
                    OrderDTO orderD = (OrderDTO) iterator.next();
                    
                    if (id != null && !id.equals("") && id.equals(orderD.getOrderID())) {
                        exist = true;
                        break;
                    }
                    
                }
                
                if (!exist) {
                    return id;
                }
                
            }
            
        } else {
            return dateID + "001";
        }
        
        return null;
        
    }
    
    public boolean existOrderID(String id) throws SQLException {
        
        if (id != null && !id.equals("")) {
            
            OrderDTO order = orderRead.getOrderByID(id);
            
            if (order != null) {
                return true;
            }
            
        } else {
            throw new PersistenceException(UNVALID_ID + "existOrderID");
        }
        
        return false;
        
    }

    @Override
    public boolean deliverOrder(OrderDTO order) throws SQLException {

        if (order != null) {
            
            if (order.getOrderID() != null && !order.getOrderID().equals("")) {
                    
                if (customerRead.existCustomerByID(order.getCustomerID())) {
                    
                    Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                    String query = "UPDATE ORDERS"
                                    + " SET"
                                    + " delivered ="
                                    + " ?"
                                    + " WHERE o"
                                    + "rderId = ?";
                    
                    PreparedStatement statement = connection.prepareStatement(query);
                    statement.setString(1, TRUE);
                    statement.setString(2, order.getOrderID());
                    
                    int response = executePreparedStatementsUpdate(
                            connection, Arrays.asList(statement));
                    
                    safeClose(connection);
                    
                    if (response == 0) {
                        throw new PersistenceException(UPDATE_FAIL);
                    } else {
                        return true;
                    }
                    
                } else {
                    throw new PersistenceException(UNVALID_CUSTOMER);
                } 
            
            } else {
                throw new PersistenceException(UNVALID_ID + "deliverOrder");
            }
            
        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }

    @Override
    public boolean cancelOrder(OrderDTO order) throws SQLException {
        
        if (order != null) {
            
            if (order.getOrderID() != null && !order.getOrderID().equals("")) {
                
                if (customerRead.existCustomerByID(order.getCustomerID())) {
                    
                    if (order.getReason() != null && !order.getReason().equals("")) {
                    
                        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                        String query = "UPDATE OR"
                                        + "DERS SET"
                                        + " canceled = ?,"
                                        + " reason = ?"
                                        + " WHERE ord"
                                        + "erId = ?";
                        
                        PreparedStatement statement = connection.prepareStatement(query);
                        statement.setString(1, TRUE);
                        statement.setString(2, order.getReason());
                        statement.setString(3, order.getOrderID());
                        
                        int response = executePreparedStatementsUpdate(
                                connection, Arrays.asList(statement));
                        
                        safeClose(connection);
                        
                        if (response == 0) {
                            throw new PersistenceException(UPDATE_FAIL);
                        } else {
                            positionWrite.inactiveAllOrderPosition(order);
                            return true;
                        }
                    
                    } else {
                        throw new PersistenceException(UNVALID_REASON);
                    } 
                    
                } else {
                    throw new PersistenceException(UNVALID_CUSTOMER);
                } 
            
            } else {
                throw new PersistenceException(UNVALID_ID + "cancelOrder");
            }
            
        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }
    
    @Override
    public boolean activateOrder(OrderDTO order) throws SQLException {
        
        if (order != null) {
            
            if (order.getOrderID() != null && !order.getOrderID().equals("")) {
                      
                if (customerRead.existCustomerByID(order.getCustomerID())) {
                    
                    Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                    String query = "UPDATE ORDER"
                                    + "S SET"
                                    + " cancele"
                                    + "d = ?"
                                    + " WHE"
                                    + "RE orderId = ?";
                    
                    PreparedStatement statement = connection.prepareStatement(query);
                    statement.setString(1, FALSE);
                    statement.setString(2, order.getOrderID());
                    
                    int response = executePreparedStatementsUpdate(
                            connection, Arrays.asList(statement));
                    
                    safeClose(connection);
                    
                    if (response == 0) {
                        throw new PersistenceException(UPDATE_FAIL);
                    } else {
                        return true;
                    }
                    
                } else {
                    throw new PersistenceException(UNVALID_CUSTOMER);
                } 
                
            
            } else {
                throw new PersistenceException(UNVALID_ID + "activateOrder");
            }
            
        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
        
    }
    
}
