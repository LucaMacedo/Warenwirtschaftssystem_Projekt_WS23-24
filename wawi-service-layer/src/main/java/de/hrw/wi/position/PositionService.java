package de.hrw.wi.position;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import de.hrw.wi.business.Position;
import de.hrw.wi.business.Product;
import de.hrw.wi.dto.PositionDTO;
//import de.hrw.wi.business.Product;
//import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.persistence_position.IPositionReadDB;
import de.hrw.wi.persistence_position.IPositionWriteDB;

public class PositionService implements IPositionService {

    IPositionReadDB positionRead;
    IPositionWriteDB positionWrite;

    public PositionService(IPositionReadDB positionRead, IPositionWriteDB positionWrite) {
        super();
        this.positionRead = positionRead;
        this.positionWrite = positionWrite;
    }

    @Override
    public boolean addPosition(Position position) throws SQLException {
        if (position == null || position.getOrderID() == null || position.getPositionID() == null
                || position.getCanceled() == null || position.getProduct() == null) {
            return false;
        }

        return !positionWrite.addPosition(position.generateDTO()).equals("");
    }

    @Override
    public boolean deletePosition(Position position) throws SQLException {
        if (position == null || position.getOrderID() == null || position.getPositionID() == null
                || position.getCanceled() == null || position.getProduct() == null) {
            return false;
        }
        return !positionWrite.removePosition(position.generateDTO()).equals("");
    }

    @Override
    public boolean updatePosition(Position position) throws SQLException {
        if (position == null || position.getOrderID() == null || position.getPositionID() == null
                || position.getCanceled() == null || position.getProduct() == null) {
            return false;
        }
        return !positionWrite.updatePosition(position.generateDTO()).equals("");
    }

    private List<Position> getAllPositions() throws SQLException {
        List<PositionDTO> allPositionsDTO = positionRead.getAllPositionList();
        List<Position> allPositions = new ArrayList<Position>();

        for (PositionDTO p : allPositionsDTO) {
            allPositions.add(generatePosition(p));
        }

        return allPositions;
    }

    @Override
    public List<Position> getPositionByOrderID(String orderID) throws SQLException {
        if (orderID == null) {
            return null;
        }
        List<Position> allPositions = getAllPositions();
        List<Position> allPositionsFromOrder = new ArrayList<Position>();

        for (Position p : allPositions) {
            if (p.getOrderID() == orderID) {
                allPositionsFromOrder.add(p);
            }
        }
        if (allPositionsFromOrder.size() == 0) {
            return null;
        }
        return allPositionsFromOrder;
    }

    @Override
    public Position getPositionByPositionID(String positionID) throws SQLException {
        return null; // generatePosition(positionRead.getPositionByID(positionID));

    }

    // // Hilfsmethode, wird in getAllPositions() verwendet
    private Position generatePosition(PositionDTO position) {
        return new Position(position.getPositionID(), position.getOrderID(),
                new Product(position.getProduct().getDescription(),
                        position.getProduct().getProductID(), position.getProduct().getSize(),
                        position.getProduct().getPriceEuro(), position.getProduct().getPriceCent()),
                position.getAmount(), position.getCanceled());
    }

    // Hier könnte noch eine Methode hin bei welcher man
    // alle Listen mit den Positionen bei einer PositionsID zurückbekommt
    // getAllPositionListsbyPositionID()

}
