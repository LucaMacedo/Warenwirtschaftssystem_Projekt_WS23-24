package de.hrw.wi.persistence_position;

import java.sql.SQLException;
import java.util.List;

import de.hrw.wi.dto.OrderDTO;
import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;

public interface IPositionReadDB {

    PositionDTO getPositionByID(String id) throws SQLException;
    
    List<PositionDTO> getAllPositionList() throws SQLException;
    
    List<PositionDTO> getALLProductPositionList(ProductDTO product) throws SQLException;
    
    List<PositionDTO> getAllOrderPositionList(OrderDTO order) throws SQLException;

    boolean existPositionByID(String id) throws SQLException;
    
    boolean existPositionsInOrder(OrderDTO order) throws SQLException;
    
}
