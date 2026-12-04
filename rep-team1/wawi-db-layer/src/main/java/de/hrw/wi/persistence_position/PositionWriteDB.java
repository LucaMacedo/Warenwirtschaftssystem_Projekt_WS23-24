package de.hrw.wi.persistence_position;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.persistence.PersistenceException;
import de.hrw.wi.persistence.RealDatabase;
import de.hrw.wi.persistence_order.IOrderReadDB;
import de.hrw.wi.persistence_order.OrderReadDB;

public class PositionWriteDB extends RealDatabase implements IPositionWriteDB {

    private static final String URL = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    private static final String UNVALID_OBJECT = "Operation Failed Unvalid Object by function: ";
    private static final String UNVALID_ID = "Operation Failed Unvalid ID by function: ";
    private static final String ADD_FAIL = "Add Position failed";
    private static final String ADD_FAIL_WRONG_ID = "Cannot Add Position: This ID is not allowed";
    private static final String UPDATE_FAIL = "Update Position failed";
    private static final String REMOVE_FAIL = "Remove Position failed";
    private static final String TRUE        = "true";
    private static final String FALSE       = "false";
    private static final String UPDATE      = "UPDATE POSITION SET";

    IPositionReadDB positionReadDB;
    IOrderReadDB    orderReadDB;
    
    public PositionWriteDB() {
        positionReadDB  = new PositionReadDB();
        orderReadDB     = new OrderReadDB();
    }

    @Override
    public String addPosition(PositionDTO position) throws SQLException {

        if (position != null) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            String query = "INSERT INTO POSITION VALUES("
                    + "?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            String id = null;

            if (position.getPositionID() != null && !position.getPositionID().equals("")) {

                if (!existPositionID(position.getPositionID())) {
                    id = position.getPositionID();
                } else {
                    id = getUniquePositionID();
                }

            } else if (position.getPositionID() == null || position.getPositionID().equals("")) {
                id = getUniquePositionID();
            } else {
                throw new PersistenceException(ADD_FAIL_WRONG_ID);
            }

            statement.setString(1, id);
            statement.setString(2, position.getOrderID());
            statement.setString(3, position.getProduct().getProductID());
            statement.setInt(4, position.getAmount());
            statement.setString(5, position.getCanceled());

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
    public String updatePosition(PositionDTO position) throws SQLException {

        if (position != null) {

            if (!positionReadDB.existPositionByID(position.getPositionID())) {
                return addPosition(position);
            } else {

                Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                String query = UPDATE
                        + " orders = ?,"
                        + " product = ?,"
                        + " ammount = ?,"
                        + " canceled = ?"
                        + " WHERE positionId = ?";

                PreparedStatement statement = connection.prepareStatement(query);

                statement.setString(1, position.getOrderID());
                statement.setString(2, position.getProduct().getProductID());
                statement.setInt(3, position.getAmount());
                statement.setString(4, position.getCanceled());
                statement.setString(5, position.getPositionID());

                int response =
                        executePreparedStatementsUpdate(connection, Arrays.asList(statement));

                safeClose(connection);

                if (response == 0) {
                    throw new PersistenceException(UPDATE_FAIL);
                } else {
                    return position.getPositionID();
                }

            }

        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }

    }

    @Override
    public String removePosition(PositionDTO position) throws SQLException {

        if (position != null) {

            if (position.getPositionID() != null && !position.getPositionID().equals("")) {

                if (positionReadDB.existPositionByID(position.getPositionID())) {

                    Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                    String query = "DELETE FROM POSITION WHERE positionId = ?";
                    PreparedStatement statement = connection.prepareStatement(query);
                    statement.setString(1, position.getPositionID());

                    int response =
                            executePreparedStatementsUpdate(connection, Arrays.asList(statement));

                    safeClose(connection);

                    if (response == 0) {
                        throw new PersistenceException(REMOVE_FAIL);
                    } else {
                        return position.getPositionID();
                    }

                } else {
                    throw new PersistenceException("Position not exist");
                }

            } else {
                throw new PersistenceException(UNVALID_ID
                        + "removePosition");
            }

        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }

    }

    public String getUniquePositionID() throws SQLException {

        List<PositionDTO> positionList = positionReadDB.getAllPositionList();

        Date date = new Date();
        @SuppressWarnings("deprecation")
        String dateID = date.toLocaleString().substring(0, 2)
                + date.toLocaleString().substring(3, 5) + date.toLocaleString().substring(6, 10);

        if (positionList.size() > 0) {

            String id;
            boolean exist = false;

            for (int i = 1; i < 1000; i++) {

                if (i > 99) {
                    id = dateID + Integer.toString(i);
                } else if (i > 9) {
                    id = dateID
                            + "0"
                            + Integer.toString(i);
                } else {
                    id = dateID
                            + "00"
                            + Integer.toString(i);
                }

                exist = false;

                for (Iterator<PositionDTO> iterator = positionList.iterator(); iterator
                        .hasNext();) {

                    PositionDTO positionDTO = (PositionDTO) iterator.next();

                    if (id != null && !id.equals("") && id.equals(positionDTO.getPositionID())) {
                        exist = true;
                        break;
                    }

                }

                if (!exist) {
                    return id;
                }

            }

        } else {
            return dateID
                    + "001";
        }

        return null;

    }

    public boolean existPositionID(String id) throws SQLException {

        if (id != null && !id.equals("")) {

            PositionDTO position = positionReadDB.getPositionByID(id);

            if (position != null) {
                return true;
            }

        } else {
            throw new PersistenceException(UNVALID_ID
                    + "existPositionID");
        }

        return false;

    }

    @Override
    public boolean activePosition(PositionDTO position) throws SQLException {
        
        if (position != null) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            String query = UPDATE
                    + " canceled = ? WHERE positionId = ?";
    
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, FALSE);
            statement.setString(2, position.getPositionID());
    
            int response =
                    executePreparedStatementsUpdate(connection, Arrays.asList(statement));
    
            safeClose(connection);
    
            if (response == 0) {
                throw new PersistenceException(UPDATE_FAIL);
            } else {
                return true;
            }

        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }

    @Override
    public boolean inactivePosition(PositionDTO position) throws SQLException {
        
        if (position != null) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            String query = UPDATE
                    + " cance"
                    + "led "
                    + "= ? W"
                    + "HERE"
                    + " positionId = ?";

            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, TRUE);
            statement.setString(2, position.getPositionID());

            int response =
                    executePreparedStatementsUpdate(connection, Arrays.asList(statement));

            safeClose(connection);

            if (response == 0) {
                throw new PersistenceException(UPDATE_FAIL);
            } else {
                return true;
            }

            

        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }

    @Override
    public boolean removeAllOrderPosition(OrderDTO order) throws SQLException {
        
        if (order != null) {

            if (order.getOrderID() != null && !order.getOrderID().equals("")) {

                Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                String query = "DELETE FROM POSITION WHERE orders = ?";
                PreparedStatement statement = connection.prepareStatement(query);
                statement.setString(1, order.getOrderID());

                int response =
                        executePreparedStatementsUpdate(connection, Arrays.asList(statement));

                safeClose(connection);

                if (response == 0) {
                    throw new PersistenceException(REMOVE_FAIL);
                } else {
                    return true;
                }

            } else {
                throw new PersistenceException(UNVALID_ID
                        + "removeAllOrderPosition");
            }

        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }

    @Override
    public boolean activeAllOrderPosition(OrderDTO order) throws SQLException {
        
        if (order != null) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            String query = UPDATE
                    + " canceled "
                    + "= ? WHERE"
                    + " ord"
                    + "ers "
                    + "= "
                    + "?";

            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, FALSE);
            statement.setString(2, order.getOrderID());

            int response =
                    executePreparedStatementsUpdate(connection, Arrays.asList(statement));

            safeClose(connection);

            if (response == 0) {
                throw new PersistenceException(UPDATE_FAIL);
            } else {
                return true;
            }

            

        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }

    @Override
    public boolean inactiveAllOrderPosition(OrderDTO order) throws SQLException {
        
        if (order != null) {
            
            OrderDTO checkOrder = orderReadDB.getOrderByID(order.getOrderID());
            
            if (!checkOrder.getPositions().isEmpty() && checkOrder.getPositions().size() > 0) {
            
                Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                String query = UPDATE
                        + " canceled = ? WHERE"
                        + " orders "
                        + "= ?";
    
                PreparedStatement statement = connection.prepareStatement(query);
                statement.setString(1, TRUE);
                statement.setString(2, order.getOrderID());
    
                int response =
                        executePreparedStatementsUpdate(connection, Arrays.asList(statement));
    
                safeClose(connection);
    
                if (response == 0) {
                    throw new PersistenceException(UPDATE_FAIL);
                } else {
                    return true;
                }

            } else {
                return true;
            }

        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }
    
}
