package de.hrw.wi.persistence_address;

import java.sql.SQLException;
import java.util.List;
import java.util.Set;

import de.hrw.wi.dto.AddressDTO;

public interface IAddressReadDB {

    /**
     * @param id
     * @return AddressDTO Address by ID
     * @throws SQLException
     */
    AddressDTO getAddressByID(String id) throws SQLException;
    
    /**
     * @return List with all Addresses
     * @throws SQLException
     */
    List<AddressDTO> getAllAddressesList() throws SQLException;

    /**
     * @return Set with all Addresses
     * @throws SQLException
     */
    Set<AddressDTO> getAllAddressesSet() throws SQLException;
    
    /**
     * @param id
     * @return boolean true, if Address ID exist
     * @throws SQLException
     */
    boolean existAddressByID(String id) throws SQLException;
    
}
