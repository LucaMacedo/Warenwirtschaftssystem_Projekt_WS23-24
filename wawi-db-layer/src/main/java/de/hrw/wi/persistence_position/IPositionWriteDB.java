package de.hrw.wi.persistence_position;

import java.sql.SQLException;

import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;

public interface IPositionWriteDB {

    String addPosition(PositionDTO position) throws SQLException;           //

    String updatePosition(PositionDTO position) throws SQLException;        //

    String removePosition(PositionDTO position) throws SQLException;        //
    
    boolean activePosition(PositionDTO position) throws SQLException;       //#
    
    boolean inactivePosition(PositionDTO position) throws SQLException;     //#
    
    boolean removeAllOrderPosition(OrderDTO order) throws SQLException;
    
    boolean activeAllOrderPosition(OrderDTO order) throws SQLException;
    
    boolean inactiveAllOrderPosition(OrderDTO order) throws SQLException;

    String getUniquePositionID() throws SQLException;                       //

    boolean existPositionID(String id) throws SQLException;                 //
    
}
