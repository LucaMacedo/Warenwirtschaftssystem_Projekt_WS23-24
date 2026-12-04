package de.hrw.wi.business;

import de.hrw.wi.dto.PositionDTO;
import de.hrw.wi.dto.ProductDTO;

public class Position {
    
    private String  positionID;
    private String  orderID;
    private Product product;
    private int     amount;
    private String  canceled;
    private int     summEuro;
    private int     summCent;
    
    private static final String DOT = ",";
    
    // Constructors
    
    public Position() {
        super();
    }

    public Position(String positionID, String orderID, Product product, int amount,
            String canceled) {
        
        super();

        if (positionID != null) {
            this.positionID = positionID;
        } else {
            this.positionID = "";
        }
        
        if (orderID != null) {
            this.orderID = orderID;
        } else {
            this.orderID = "";
        }
        
        if (product != null) {
            this.product = product;
        } else {
            this.product = new Product();
        }
        
        this.amount     = amount;
        
        if (canceled != null) {
            this.canceled = canceled;
        } else {
            this.canceled = "false";
        }
        
        summEuro = product.getPriceEuro() * this.amount;
        summCent = product.getPriceCent() * this.amount;
        
        for (int i = summCent; i > 100; i -= 100) {
            summCent -= 100;
            summEuro++;
        }
        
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

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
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
    
    public PositionDTO generateDTO() {
        
        return new PositionDTO(
                this.positionID,
                this.orderID,
                new ProductDTO(
                        this.product.getProductCode(),
                        this.product.getName(),
                        this.product.getPriceEuro(),
                        this.product.getPriceCent()),
                this.amount,
                this.canceled);
        
    }
    
    public void display() {
        
        System.out.println(
                "\t Position ID : " + this.positionID 
                + " | Canceled: " + this.canceled);
        
        System.out.println(
                "\t Product  ID : " + this.product.getProductCode() 
                + "\t | Name    : " + this.product.getName());
        
        System.out.println("\t Price       : " 
                + this.product.getPriceEuro() 
                + DOT + this.product.getPriceCent()
                + "\t\t | Ammount : " + this.amount);
        
        System.out.println("\t Summ        : " + this.summEuro + DOT + this.summCent);
        
    }
    
}
