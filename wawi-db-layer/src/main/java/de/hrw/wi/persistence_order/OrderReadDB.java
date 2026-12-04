package de.hrw.wi.persistence_order;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import de.hrw.wi.dto.CustomerDTO;
import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;
import de.hrw.wi.persistence.RealDatabase;
import de.hrw.wi.persistence_position.IPositionReadDB;
import de.hrw.wi.persistence_position.PositionReadDB;

public class OrderReadDB extends RealDatabase implements IOrderReadDB {

    private static final String URL = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER = "sa";
    private static final String PASSWORD = "";
    private static final String SELECT = "SELECT * FROM ORDERS";
    private static final String FALSE = "false";
    private static final String TRUE = "true";
    // private static final String NO_DATA = "No Data by the Query:";

    IPositionReadDB positionReadDB;

    public OrderReadDB() {
        positionReadDB = new PositionReadDB();
    }

    @Override
    public OrderDTO getOrderByID(String id) throws SQLException {

        if (id != null && !id.equals("")) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement = connection.prepareStatement(SELECT
                    + " WHERE orderId = ?");
            statement.setString(1, id);
            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                 * System.out.println(NO_DATA + statement.toString() +
                 * " by function getAddressByID");
                 */
                System.out.print("");
            } else {
                while (result.next()) {

                    
                    List<PositionDTO> positionsList = 
                    positionReadDB.getAllOrderPositionList(new OrderDTO(result.getString(1)));
                    
                    OrderDTO order = new OrderDTO(result.getString(1),
                                                  result.getString(2),
                                                  result.getString(3),
                                                  result.getString(4),
                                                  result.getInt(5),
                                                  result.getInt(6),
                                                  positionsList);
                    

                    order.setCanceled(result.getString(7));
                    order.setReason(result.getString(8));
                    order.setDelivered(result.getString(9));

                    return order;

                }
            }
        }

        return null;
    }

    @Override
    public List<OrderDTO> getAllOrderList() throws SQLException {

        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement statement = connection.prepareStatement(SELECT);
        ResultSet result = statement.executeQuery();
        List<OrderDTO> orderList = new ArrayList<OrderDTO>();

        if (!result.isBeforeFirst()) {
            /*
             * System.out.println(NO_DATA + statement.toString() + " by function " +
             * "getAllCustomerList");
             */
            return orderList;
        } else {
            while (result.next()) {

                List<PositionDTO> positionsList =
                        positionReadDB.getAllOrderPositionList(new OrderDTO(result.getString(1)));

                OrderDTO order = new OrderDTO(result.getString(1), result.getString(2),
                        result.getString(3), result.getString(4), result.getInt(5),
                        result.getInt(6), positionsList);

                order.setCanceled(result.getString(7));
                order.setReason(result.getString(8));
                order.setDelivered(result.getString(9));

                orderList.add(order);

            }
            return orderList;
        }

    }

    @Override

    public List<OrderDTO> getAllOrderByDateList(OrderDTO order) throws SQLException {

        List<OrderDTO> orderList = new ArrayList<OrderDTO>();

        if (order != null) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            
            PreparedStatement statement = 
                    connection.prepareStatement(
                            SELECT + " WHERE date = ?");

            statement.setString(1, order.getDate());
            
            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                 * System.out.println(NO_DATA + statement.toString() + " by function " +
                 * "getAllCustomerList");
                 */
                return orderList;
            } else {
                while (result.next()) {

                    List<PositionDTO> positionsList = positionReadDB
                            .getAllOrderPositionList(new OrderDTO(result.getString(1)));

                    OrderDTO orderResult = new OrderDTO(result.getString(1), result.getString(2),
                            result.getString(3), result.getString(4), result.getInt(5),
                            result.getInt(6), positionsList);

                    orderResult.setCanceled(result.getString(7));
                    orderResult.setReason(result.getString(8));
                    orderResult.setDelivered(result.getString(9));

                    orderList.add(orderResult);

                }

            }

        }

        return orderList;

    }

    @Override
    public List<OrderDTO> getAllOrderByProductList(ProductDTO product) throws SQLException {

        List<OrderDTO> orderList = new ArrayList<OrderDTO>();

        if (product != null) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement = connection.prepareStatement(SELECT);

            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                 * System.out.println(NO_DATA + statement.toString() + " by function " +
                 * "getAllCustomerList");
                 */
                return orderList;
            } else {

                OrderDTO orderResult;

                while (result.next()) {

                    List<PositionDTO> positionsList = positionReadDB
                            .getAllOrderPositionList(new OrderDTO(result.getString(1)));

                    for (Iterator<PositionDTO> iterator = positionsList.iterator(); iterator
                            .hasNext();) {

                        PositionDTO position = (PositionDTO) iterator.next();

                        if (position.getOrderID().equals(result.getString(1)) && position
                                .getProduct().getProductID().equals(product.getProductID())) {

                            orderResult = new OrderDTO(result.getString(1), result.getString(2),
                                    result.getString(3), result.getString(4), result.getInt(5),
                                    result.getInt(6), positionsList);

                            orderResult.setCanceled(result.getString(7));
                            orderResult.setReason(result.getString(8));
                            orderResult.setDelivered(result.getString(9));

                            orderList.add(orderResult);

                            break;

                        }

                    }

                }

            }

        }

        return orderList;

    }

    @Override
    public List<OrderDTO> getAllOrderByCustomerList(OrderDTO order) throws SQLException {

        List<OrderDTO> orderList = new ArrayList<OrderDTO>();

        if (order != null) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement
            = connection.prepareStatement(SELECT + " WHERE customer = ?");

            statement.setString(1, order.getCustomerID());
            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                 * System.out.println(NO_DATA + statement.toString() + " by function " +
                 * "getAllCustomerList");
                 *
                    System.out.println(NO_DATA
                        + statement.toString()
                        + " by function "
                        + "getAllCustomerList");
                */
                return orderList;
            } else {
                while (result.next()) {

                    List<PositionDTO> positionsList = positionReadDB
                            .getAllOrderPositionList(new OrderDTO(result.getString(1)));

                    OrderDTO orderResult = new OrderDTO(result.getString(1), result.getString(2),
                            result.getString(3), result.getString(4), result.getInt(5),
                            result.getInt(6), positionsList);

                    orderResult.setCanceled(result.getString(7));
                    orderResult.setReason(result.getString(8));
                    orderResult.setDelivered(result.getString(9));

                    orderList.add(orderResult);

                }

            }

        }

        return orderList;

    }

    @Override
    public List<OrderDTO> getAllOrderByCustomerList(CustomerDTO customer) throws SQLException {

        List<OrderDTO> orderList = new ArrayList<OrderDTO>();

        if (customer != null) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement
            = connection.prepareStatement(SELECT + " WHERE "
                    + "customer = ?");
            statement.setString(1, customer.getCustomerID());
            ResultSet result = statement.executeQuery();

            if (!result.isBeforeFirst()) {
                /*
                 * 
                 * System.out.println(NO_DATA + statement.toString() + " by function " +
                 * "getAllCustomerList");
                 *
                    System.out.println(NO_DATA
                        + statement.toString()
                        + " by function "
                        + "getAllCustomerList");
                */
                return orderList;
            } else {
                while (result.next()) {

                    List<PositionDTO> positionsList = positionReadDB
                            .getAllOrderPositionList(new OrderDTO(result.getString(1)));

                    OrderDTO orderResult = new OrderDTO(result.getString(1), result.getString(2),
                            result.getString(3), result.getString(4), result.getInt(5),
                            result.getInt(6), positionsList);

                    orderResult.setCanceled(result.getString(7));
                    orderResult.setReason(result.getString(8));
                    orderResult.setDelivered(result.getString(9));

                    orderList.add(orderResult);

                }

            }

        }

        return orderList;

    }

    @Override
    public List<OrderDTO> getAllActiveOrderList() throws SQLException {

        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement statement = connection.prepareStatement(SELECT
                + " WHERE canceled = ? "
                + "AND delivered = ?");
        statement.setString(1, FALSE);
        statement.setString(2, FALSE);
        ResultSet result = statement.executeQuery();
        List<OrderDTO> orderList = new ArrayList<OrderDTO>();

        if (!result.isBeforeFirst()) {
            /*
             * System.out.println(NO_DATA + statement.toString() + " by function " +
             * "getAllCustomerList");
             */
            return orderList;
        } else {
            while (result.next()) {

                List<PositionDTO> positionsList =
                        positionReadDB.getAllOrderPositionList(new OrderDTO(result.getString(1)));

                OrderDTO order = new OrderDTO(result.getString(1), result.getString(2),
                        result.getString(3), result.getString(4), result.getInt(5),
                        result.getInt(6), positionsList);

                order.setCanceled(result.getString(7));
                order.setReason(result.getString(8));
                order.setDelivered(result.getString(9));

                orderList.add(order);

            }
            return orderList;
        }

    }

    @Override
    public List<OrderDTO> getAllCanceledOrderList() throws SQLException {

        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement statement = connection.prepareStatement(SELECT
                + " WHERE canceled = ? AND delivered = ?");
        statement.setString(1, TRUE);
        statement.setString(2, FALSE);
        ResultSet result = statement.executeQuery();
        List<OrderDTO> orderList = new ArrayList<OrderDTO>();

        if (!result.isBeforeFirst()) {
            /*
             * System.out.println(NO_DATA + statement.toString() + " by function " +
             * "getAllCustomerList");
             */
            return orderList;
        } else {
            while (result.next()) {

                List<PositionDTO> positionsList =
                        positionReadDB.getAllOrderPositionList(new OrderDTO(result.getString(1)));

                OrderDTO order = new OrderDTO(result.getString(1), result.getString(2),
                        result.getString(3), result.getString(4), result.getInt(5),
                        result.getInt(6), positionsList);

                order.setCanceled(result.getString(7));
                order.setReason(result.getString(8));
                order.setDelivered(result.getString(9));

                orderList.add(order);

            }
            return orderList;
        }

    }

    @Override
    public List<OrderDTO> getAllDeliveredOrderList() throws SQLException {

        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement statement = connection.prepareStatement(SELECT
                + " WHERE delivered = ?");
        statement.setString(1, TRUE);
        ResultSet result = statement.executeQuery();
        List<OrderDTO> orderList = new ArrayList<OrderDTO>();

        if (!result.isBeforeFirst()) {
            /*
             * System.out.println(NO_DATA + statement.toString() + " by function " +
             * "getAllCustomerList");
             */
            return orderList;
        } else {
            while (result.next()) {

                List<PositionDTO> positionsList =
                        positionReadDB.getAllOrderPositionList(new OrderDTO(result.getString(1)));

                OrderDTO order = new OrderDTO(result.getString(1), result.getString(2),
                        result.getString(3), result.getString(4), result.getInt(5),
                        result.getInt(6), positionsList);

                order.setCanceled(result.getString(7));
                order.setReason(result.getString(8));
                order.setDelivered(result.getString(9));

                orderList.add(order);

            }
            return orderList;
        }

    }

}