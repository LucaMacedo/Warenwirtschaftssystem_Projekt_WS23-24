package de.hrw.wi.dto;

public class PositionDTO {

    String      positionID;
    String      orderID;
    ProductDTO  product;
    int         amount;
    String      canceled;    
    
    public PositionDTO(String positionID, String orderID, ProductDTO product, int amount) {
        super();
        this.positionID = positionID;
        this.orderID    = orderID;
        this.product    = product;
        this.amount     = amount;
        this.canceled   = "false";
    }

    public PositionDTO(
            String positionID, String orderID, ProductDTO product, int amount, String canceled) {
        super();
        this.positionID = positionID;
        this.orderID    = orderID;
        this.product    = product;
        this.amount     = amount;
        this.canceled   = canceled;
    }

    public String getPositionID() {
        return positionID;
    }

    public void setPositionID(String positionID) {
        this.positionID = positionID;
    }

    public String getOrderID() {
        return orderID;
    }

    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public ProductDTO getProduct() {
        return product;
    }

    public void setProduct(ProductDTO product) {
        this.product = product;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getCanceled() {
        return canceled;
    }

    public void setCanceled(String canceled) {
        this.canceled = canceled;
    }
    
}
