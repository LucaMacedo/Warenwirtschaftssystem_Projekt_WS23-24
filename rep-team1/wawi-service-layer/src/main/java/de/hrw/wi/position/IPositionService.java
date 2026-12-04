package de.hrw.wi.position;

import java.sql.SQLException;
import java.util.List;

import de.hrw.wi.business.Position;

public interface IPositionService {

    /**
     * Position hinzufügen
     * 
     * @param position
     * @return boolean true if Position could be added
     * @throws SQLException
     */
    boolean addPosition(Position position) throws SQLException;

    /**
     * Position löschen
     * 
     * @param position
     * @return boolean true if Position could be deleted
     * @throws SQLException
     */
    boolean deletePosition(Position position) throws SQLException;

    /**
     * Position aktualisieren
     * 
     * @param position
     * @return boolean true if Position could be updated
     * @throws SQLException
     */
    boolean updatePosition(Position position) throws SQLException;

    /**
     * Liefert Position(en) der angegebenen Bestellung zurück
     * 
     * @param orderID
     * @return List of Positions
     * @throws SQLException
     */
    List<Position> getPositionByOrderID(String orderID) throws SQLException;

    /**
     * Liefert Position(en) der angegebenen ID zurück
     * 
     * @param positionID
     * @return List of Positions
     * @throws SQLException
     */
    Position getPositionByPositionID(String positionID) throws SQLException;

}
