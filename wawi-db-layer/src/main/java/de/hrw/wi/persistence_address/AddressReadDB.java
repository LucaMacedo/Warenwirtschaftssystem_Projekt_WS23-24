package de.hrw.wi.persistence_address;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import de.hrw.wi.dto.AddressDTO;

public class AddressReadDB implements IAddressReadDB {

    private static final String URL         = "jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db";
    private static final String USER        = "sa";
    private static final String PASSWORD    = "";
    private static final String SELECT      = "SELECT * FROM ADDRESS";
  //private static final String NO_DATA     = "No Data by the Query:";
    
    @Override
    public AddressDTO getAddressByID(String id) throws SQLException {
        
        if (id != null && !id.equals("")) {

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            PreparedStatement statement =
                    connection.prepareStatement(SELECT + " WHERE addressId = ?");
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
                    
                    AddressDTO address = new AddressDTO(result.getString(1),
                                                        result.getString(2),
                                                        result.getString(3),
                                                        result.getString(4),
                                                        result.getString(5),
                                                        result.getString(6),
                                                        result.getString(7));
                    
                    address.setActive(result.getString(8)); // Konstruktorobergrenze war 7
                    
                    
                    return address;
                    
                }
            }
        }

        return null;
        
    }

    @Override
    public List<AddressDTO> getAllAddressesList() throws SQLException {

        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement statement = connection.prepareStatement(SELECT);
        ResultSet result = statement.executeQuery();
        List<AddressDTO> addressesSet = new ArrayList<AddressDTO>();

        if (!result.isBeforeFirst()) {
            /*
            System.out.println(NO_DATA
                    + statement.toString()
                    + " by function "
                    + "getAllCustomerList");
            */
            return addressesSet;
        } else {
            while (result.next()) {
                AddressDTO address = new AddressDTO(result.getString(1),
                                                    result.getString(2),
                                                    result.getString(3),
                                                    result.getString(4),
                                                    result.getString(5),
                                                    result.getString(6),
                                                    result.getString(7));
                address.setActive(result.getString(8)); // Konstruktorobergrenze war 7
                addressesSet.add(address);   
            }
            return addressesSet;
        }
    }

    @Override
    public Set<AddressDTO> getAllAddressesSet() throws SQLException {

        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
        PreparedStatement statement = connection.prepareStatement(SELECT);
        ResultSet result = statement.executeQuery();
        Set<AddressDTO> addressesSet = new HashSet<AddressDTO>();

        if (!result.isBeforeFirst()) {
            /*
            System.out.println(NO_DATA
                    + statement.toString()
                    + " by function "
                    + "getAllCustomerList");
            */
            return addressesSet;
        } else {
            while (result.next()) { 
                AddressDTO address = new AddressDTO(result.getString(1),
                        result.getString(2),
                        result.getString(3),
                        result.getString(4),
                        result.getString(5),
                        result.getString(6),
                        result.getString(7));
                address.setActive(result.getString(8));
                addressesSet.add(address); 
            }
            return addressesSet;
        }
    }

    @Override
    public boolean existAddressByID(String id) throws SQLException {
        if (id != null && !id.equals("")) {
            AddressDTO customer = getAddressByID(id);
            if (customer != null) {
                return true;
            }
        }
        return false;    
    }
    
}
