package de.hrw.wi.persistence_address;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import de.hrw.wi.dto.AddressDTO;
import de.hrw.wi.persistence.PersistenceException;
import de.hrw.wi.persistence.RealDatabase;

public class AddressWriteDB extends RealDatabase implements IAddressWriteDB {

    private static final String URL         = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER        = "sa";
    private static final String PASSWORD    = "";
    
    private static final String UNVALID_OBJECT    = "Operation Failed Unvalid Object by function: ";
    private static final String UNVALID_ID        = "Operation Failed Unvalid ID by function: ";
    private static final String ADD_FAIL          = "Add Address failed";
    private static final String ADD_FAIL_WRONG_ID = "Cannot Add Address: This ID is not allowed";
    private static final String UPDATE_FAIL       = "Update Address failed";
    private static final String REMOVE_FAIL       = "Remove Address failed";
    
    private static final String ACTIVE       = "true";
    private static final String INACTIVE     = "false";
    
    private IAddressReadDB  addressReadDB;
    
    public AddressWriteDB() {
        addressReadDB   = new AddressReadDB();
    }
    
    @Override
    public String addAddress(AddressDTO address) throws SQLException {
        
        if (address != null) {
            
            Connection connection    = DriverManager.getConnection(URL, USER, PASSWORD);
            String query = "INSERT INTO ADDRESS VALUES("
                    + "?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            String id = null;
            
            if (address.getAddressID() != null && !address.getAddressID().equals("")
                && address.getAddressID().length() == 11) {
                
                if (!existAddressID(address.getAddressID())) {
                    id = address.getAddressID();
                } else {
                    id = getUniqueAddressID();
                }
                
            } else if (address.getAddressID() == null || address.getAddressID().equals("")) {
                id = getUniqueAddressID();
            } else {
                throw new PersistenceException(ADD_FAIL_WRONG_ID);
            }
            
            statement.setString(1, id);
            statement.setString(2, address.getStreet());
            statement.setString(3, address.getStreetnumber());
            statement.setString(4, address.getPostalCode());
            statement.setString(5, address.getCity());
            statement.setString(6, address.getCountry());
            statement.setString(7, address.getAffix());
            statement.setString(8, ACTIVE);
            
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
    public String updateAddress(AddressDTO address) throws SQLException {
        
        if (address != null) {
                 
            if (!addressReadDB.existAddressByID(address.getAddressID())) {
                return addAddress(address);
            } else {
                
                Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                String query = "UPDATE ADDRESS SET street = ?,"
                                + " street_number = ?,"
                                + " postalcode = ?,"
                                + " city = ?,"
                                + " country = ?,"
                                + " affix = ?,"
                                + " active = ? WHERE addressId = ?";
                
                PreparedStatement statement = connection.prepareStatement(query);
                
                statement.setString(1, address.getStreet());
                statement.setString(2, address.getStreetnumber());
                statement.setString(3, address.getPostalCode());
                statement.setString(4, address.getCity());
                statement.setString(5, address.getCountry());
                statement.setString(6, address.getAffix());
                statement.setString(7, address.getActive());
                statement.setString(8, address.getAddressID());
                
                int response = executePreparedStatementsUpdate(
                        connection, Arrays.asList(statement));
                
                safeClose(connection);
                
                if (response == 0) {
                    throw new PersistenceException(UPDATE_FAIL);
                } else {
                    return address.getAddressID();
                }
                
            }
            
        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }

    @Override
    public String removeAddress(AddressDTO address) throws SQLException {
        
        if (address != null) {
            
            if (address.getAddressID() != null && !address.getAddressID().equals("")) {
                
                if (addressReadDB.existAddressByID(address.getAddressID())) {
                    
                    if (addressReadDB.getAddressByID(
                            address.getAddressID()).getActive().equals(INACTIVE)) {
                        
                        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                        String query = "DELETE FROM ADDRESS WHERE addressId = ?";
                        PreparedStatement statement = connection.prepareStatement(query);
                        statement.setString(1, address.getAddressID());
                        
                        int response = executePreparedStatementsUpdate(
                                connection, Arrays.asList(statement));
                        
                        safeClose(connection);
                        
                        if (response == 0) {
                            throw new PersistenceException(REMOVE_FAIL);
                        } else {
                            return address.getAddressID();
                        }
                        
                    } else {
                        //throw new PersistenceException("Addres is used");
                        return "";
                    }
                } else {
                    throw new PersistenceException("Addres not exist");
                }
                
            } else {
                throw new PersistenceException(UNVALID_ID + "removeAddress");
            }    
                
        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }
    
    public boolean setActiveAddress(AddressDTO address) throws SQLException {
        
        if (address != null) {
            
            if (address.getAddressID() != null && !address.getAddressID().equals("")) {
                
                Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                String query = "UPDATE ADDRESS SET"
                                + " active = ?"
                                + " WHERE"
                                + " addressId = ?";
                
                PreparedStatement statement = connection.prepareStatement(query);
                
                statement.setString(1, ACTIVE);
                statement.setString(2, address.getAddressID());
                
                int response = executePreparedStatementsUpdate(
                        connection, Arrays.asList(statement));
                
                safeClose(connection);
                
                if (response == 0) {
                    throw new PersistenceException(UPDATE_FAIL);
                } else {
                    return true;
                }
            
            } else {
                throw new PersistenceException(UNVALID_ID + "activeCustomer");
            }
            
        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }
    
    public boolean setInactiveAddress(AddressDTO address) throws SQLException {
        
        if (address != null) {
            
            if (address.getAddressID() != null && !address.getAddressID().equals("")) {
                
                Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                String query = "UPDATE ADDRESS SET active = ?"
                                + " WHERE addressId = ?";
                
                PreparedStatement statement = connection.prepareStatement(query);
                
                statement.setString(1, INACTIVE);
                statement.setString(2, address.getAddressID());
                
                int response = executePreparedStatementsUpdate(
                        connection, Arrays.asList(statement));
                
                safeClose(connection);
                
                if (response == 0) {
                    throw new PersistenceException(UPDATE_FAIL);
                } else {
                    return true;
                }
            
            } else {
                throw new PersistenceException(UNVALID_ID + "inactiveCustomer");
            }
            
        } else {
            throw new PersistenceException(UNVALID_OBJECT);
        }
        
    }
    
    private String getUniqueAddressID() throws SQLException {
        
        List<AddressDTO> addressesList = addressReadDB.getAllAddressesList();
        
        Date    date  = new Date();
        @SuppressWarnings("deprecation")
        String dateID = date.toLocaleString().substring(0, 2)
                      + date.toLocaleString().substring(3, 5)
                      + date.toLocaleString().substring(6, 10);
        
        if (addressesList.size() > 0) {
            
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
                
                for (Iterator<AddressDTO> iterator = addressesList.iterator();
                        iterator.hasNext();) {
                    
                    AddressDTO addressDTO = (AddressDTO) iterator.next();
                    
                    if (id != null && !id.equals("") && id.equals(addressDTO.getAddressID())) {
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
    
    private boolean existAddressID(String id) throws SQLException {
        
        if (id != null && !id.equals("")) {
            
            AddressDTO customer = addressReadDB.getAddressByID(id);
            
            if (customer != null) {
                return true;
            }
            
        } else {
            throw new PersistenceException(UNVALID_ID + "existAddressID");
        }
        
        return false;
        
    }

}
