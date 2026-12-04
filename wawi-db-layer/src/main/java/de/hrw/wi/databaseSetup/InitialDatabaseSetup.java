/**
* 
*/
package de.hrw.wi.databaseSetup;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * @author andriesc
 *
 */
public final class InitialDatabaseSetup {

    private InitialDatabaseSetup() {
        // vermeiden, dass der Konstruktur dieser Hilfsklasse aufgerufen wird:
        // Deshalb Sichtbarkeit private
    }
    
    // Debuging
    static boolean drop        = false;
    static boolean address     = false;
    static boolean price       = false;
    static boolean warehouse   = false;
    static boolean customer    = false;
    static boolean product     = false;
    static boolean stock       = false;
    static boolean orders      = false;
    static boolean position    = false;
    
    // Checkstyle conflicts
    private static final String CHECKSTYLE_1    = "0,";
    private static final String CHECKSTYLE_2    = "1,";
    private static final String CHECKSTYLE_3    = "1)";
    private static final String CHECKSTYLE_4    = "2)";
    private static final String CHECKSTYLE_5    = "3)";
    private static final String CHECKSTYLE_6    = "5)";
    private static final String CHECKSTYLE_7    = "3,";
    
    // Functions
    
    private static final String ACTIVE_FUNCTION = "active varchar (5))";
    private static final String ACTIVE          = "'true')";
    private static final String INACTIVE        = "'false')";
    
    private static final String CANCELED        = "'true',";
    private static final String NOT_CANCELED    = "'false',";
    
    private static final String CANCELED_POS        = ACTIVE;
    private static final String NOT_CANCELED_POS    = INACTIVE;
    
    private static final String DELIVERED        = ACTIVE;
    private static final String NOT_DELIVERED    = INACTIVE;
    
    // Foreign keys
    private static final String REFERENCE_ADDRESS
    = "address varchar(11) FOREIGN KEY REFERENCES ADDRESS(addressID),";
    private static final String REFERENCE_CUSTOMER
    = "customer varchar(11) FOREIGN KEY REFERENCES CUSTOMER(customerId),";
    private static final String REFERENCE_PRODUCT
    = "product varchar(13) FOREIGN KEY REFERENCES PRODUCTS(articleCode),";
    private static final String REFERENCE_ARTICLECODE
    = "articleCode varchar(13) FOREIGN KEY REFERENCES PRODUCTS(articleCode),";
    private static final String REFERENCE_ORDER
    = "orders varchar(14) FOREIGN KEY REFERENCES ORDERS(orderId),";
    private static final String REFERENCE_WAREHOUSE
    = "number INTEGER FOREIGN KEY REFERENCES WAREHOUSES(number),";
    
    // Create Values
    private static final String INSERT_INTO_ADDRESS      = "INSERT INTO ADDRESS VALUES (";
    private static final String INSERT_INTO_WAREHOUSES   = "INSERT INTO WAREHOUSES VALUES (";
    private static final String INSERT_INTO_CUSTOMER     = "INSERT INTO CUSTOMER VALUES (";
    private static final String INSERT_INTO_PRODUCTS     = "INSERT INTO PRODUCTS VALUES (";
    private static final String INSERT_INTO_STOCK        = "INSERT INTO STOCK VALUES (";
    private static final String INSERT_INTO_ORDERS       = "INSERT INTO ORDERS VALUES (";
    private static final String INSERT_INTO_POSITION     = "INSERT INTO POSITION VALUES (";
    
    // Address IDs
    private static final String ADDRESS_ID_001 = "'08062023001',";   //08062023XXX
    private static final String ADDRESS_ID_002 = "'08062023002',";
    private static final String ADDRESS_ID_003 = "'08062023003',";
    private static final String ADDRESS_ID_004 = "'08062023004',";
    private static final String ADDRESS_ID_005 = "'08062023005',";
    private static final String ADDRESS_ID_006 = "'08062023006',";
    
    // Warehouse Numbers
    private static final String WAREHOUSE_NUMBER_001 = CHECKSTYLE_1;
    private static final String WAREHOUSE_NUMBER_002 = CHECKSTYLE_2;
    
    // Customer IDs
    private static final String CUSTOMER_ID_001 = "'19052023001',";
    private static final String CUSTOMER_ID_002 = "'19052023002',";
    private static final String CUSTOMER_ID_003 = "'19052023003',";
    private static final String CUSTOMER_ID_004 = "'19052023004',";
    private static final String CUSTOMER_ID_005 = "'19052023005',";
    private static final String CUSTOMER_ID_006 = "'19052023006',";
    
    // Product Codes
    private static final String PRODUCT_CODE_001  = "'8806085948587',";   // ? (Andreisens)
    private static final String PRODUCT_CODE_002  = "'0885909560462',";
    private static final String PRODUCT_CODE_003  = "'0636926062442',";
    private static final String PRODUCT_CODE_004  = "'8806084893826',";
    private static final String PRODUCT_CODE_005  = "'4250366833286',";
    private static final String PRODUCT_CODE_006  = "'0799637096608',";
    
    // Stock Bins
    private static final String STOCK_BIN_001  = CHECKSTYLE_1;
    private static final String STOCK_BIN_002  = CHECKSTYLE_2;
    private static final String STOCK_BIN_003  = "2,";        
    private static final String STOCK_BIN_004  = CHECKSTYLE_7;
    private static final String STOCK_BIN_005  = "4,";
    private static final String STOCK_BIN_006  = "5,";
    private static final String STOCK_BIN_007  = "6,";
    
    // Orders IDs
    
    private static final String ORDERS_ID_001 = "'19052023001001',";
    private static final String ORDERS_ID_002 = "'19052023001002',";
    private static final String ORDERS_ID_003 = "'19052023002001',";
    private static final String ORDERS_ID_004 = "'19052023002002',";
    private static final String ORDERS_ID_005 = "'19052023003001',";
    private static final String ORDERS_ID_006 = "'19052023003002',";
    
    // Position IDs
    
    private static final String POSITION_ID_001 = "'19052023001001001',";
    private static final String POSITION_ID_002 = "'19052023001001002',";
    private static final String POSITION_ID_003 = "'19052023001002001',";
    private static final String POSITION_ID_004 = "'19052023001002002',";
    private static final String POSITION_ID_005 = "'19052023002001001',";
    private static final String POSITION_ID_006 = "'19052023002002001',";
    
    /**
     * Erzeugt Datenbank mit Test-Daten.
     * 
     * @param args
     *            wird nicht ausgewertet
     * @throws SQLException
     *             Bei Problemen mit der DB-Erzeugung
     */
    public static void main(String[] args) throws SQLException {

        // Set Connection
        
        Connection c = 
        DriverManager.getConnection("jdbc:hsqldb:file:../wawi-db-layer/database/wawi_db", "sa", "");
        c.setAutoCommit(false);

        try {
            
            // Drop Tables if exist
            drop        = dropTables(c);
            
            // Create Tables and Values
            address     = address(c);
            warehouse   = warehouse(c);
            customer    = customer(c);
            product     = product(c);
            stock       = stock(c);
            orders      = orders(c);
            position    = position(c);
            
        } catch (SQLException e) {
            
            System.out.println("");
            System.out.println("Dropping Tables was success: " + drop);
            System.out.println("Tabel ADDRESS   was success: " + address);
            System.out.println("Tabel WAREHOUSE was success: " + warehouse);
            System.out.println("Tabel CUSTOMER  was success: " + customer);
            System.out.println("Tabel PRODUCT   was success: " + product);
            System.out.println("Tabel STOCK     was success: " + stock);
            System.out.println("Tabel ORDERS    was success: " + orders);
            System.out.println("Tabel POSITION  was success: " + position);
            System.out.println("");
            System.out.println(e);
            System.out.println("");
            
        }
                
        // Close Connection

        c.commit();
        c.close();

    }
    
    private static boolean dropTables(Connection connection) throws SQLException {
        
        connection.createStatement().executeQuery("DROP TABLE POSITION IF EXISTS");
        connection.createStatement().executeQuery("DROP TABLE ORDERS IF EXISTS");
        connection.createStatement().executeQuery("DROP TABLE STOCK IF EXISTS");
        connection.createStatement().executeQuery("DROP TABLE PRICE IF EXISTS");
        connection.createStatement().executeQuery("DROP TABLE PRODUCTS IF EXISTS");
        connection.createStatement().executeQuery("DROP TABLE CUSTOMER IF EXISTS");
        connection.createStatement().executeQuery("DROP TABLE WAREHOUSES IF EXISTS");
        connection.createStatement().executeQuery("DROP TABLE ADDRESS IF EXISTS");
        
        return true;
            
    }
    
    // contains: -
    private static boolean address(Connection connection) throws SQLException {
        
        final String germany = "'Germany',";
        
        connection.createStatement().executeQuery("CREATE TABLE ADDRESS ("
                + "addressId varchar (11) PRIMARY KEY,"
                + "street varchar (50),"
                + "street_number varchar(50),"
                + "postalcode varchar (50),"
                + "city varchar (50),"
                + "country varchar (50),"
                + "affix varchar (50),"
                + ACTIVE_FUNCTION);
        
        connection.createStatement().executeQuery(INSERT_INTO_ADDRESS
                + ADDRESS_ID_001
                + "'Delitzscher Str',"
                + "'14',"
                + "'88094',"
                + "'Friedrichshafen',"
                + germany
                + "'1.Stock',"
                + ACTIVE);
        
        connection.createStatement().executeQuery(INSERT_INTO_ADDRESS
                + ADDRESS_ID_002
                + "'Frankfurter Str',"
                + "'13',"
                + "'88045',"
                + "'Meersburg',"
                + germany
                + "'12.Stock',"
                + ACTIVE);
        
        connection.createStatement().executeQuery(INSERT_INTO_ADDRESS
                + ADDRESS_ID_003
                + "'Bridgestreet',"
                + "'10',"
                + "'45654',"
                + "'London',"
                + "'England',"
                + "'1st level',"
                + ACTIVE);
        
        connection.createStatement().executeQuery(INSERT_INTO_ADDRESS
                + ADDRESS_ID_004
                + "'Lange Str',"
                + "'16',"
                + "'057485',"
                + "'Meckenbeuren',"
                + germany
                + "'abc',"
                + ACTIVE);
        
        connection.createStatement().executeQuery(INSERT_INTO_ADDRESS
                + ADDRESS_ID_005
                + "'Sommer Str',"
                + "'15',"
                + "'057487',"
                + "'Basel',"
                + "'Schweiz',"
                + "'qwe',"
                + ACTIVE);
        
        connection.createStatement().executeQuery(INSERT_INTO_ADDRESS
                + ADDRESS_ID_006
                + "'Bahnhof Str',"
                + "'38a',"
                + "'054564',"
                + "'Muenchen',"
                + germany
                + "'xyz',"
                + INACTIVE);
        
        return true;
        
    }
    

    // contains: -
    private static boolean warehouse(Connection connection) throws SQLException {
        
        final String bin        = "30,";
        final String maxSize    = CHECKSTYLE_6;
        
        connection.createStatement().executeQuery("CREATE TABLE WAREHOUSES ("
                + "number INTEGER PRIMARY KEY,"
                + "maxBin INTEGER,"
                + "maxSize INTEGER)");
        
        connection.createStatement().executeQuery(INSERT_INTO_WAREHOUSES
                + WAREHOUSE_NUMBER_001
                + bin
                + maxSize);
        
        connection.createStatement().executeQuery(INSERT_INTO_WAREHOUSES
                + WAREHOUSE_NUMBER_002
                + bin
                + "10)");
        
        return true;
        
    }
    
    
    // contains: address
    private static boolean customer(Connection connection) throws SQLException {

        final String man    = "'male',";
        final String woman  = "'female',";
        
        connection.createStatement().executeQuery("CREATE TABLE CUSTOMER ("
                + "customerId varchar (11) PRIMARY KEY,"
                + "prename varchar (50),"
                + "lastname varchar (50),"
                + "gender varchar (10),"
                + "birthdate varchar (50),"
                + REFERENCE_ADDRESS
                + "email varchar (50),"
                + "phone varchar (50),"
                + ACTIVE_FUNCTION);
        
        connection.createStatement().executeQuery(INSERT_INTO_CUSTOMER
                + CUSTOMER_ID_001
                + "'Sara',"
                + "'Gutenberg',"
                + woman
                + "'21.06.1990',"
                + ADDRESS_ID_001
                + "'sara.g@gamil.com',"
                + "'015167876',"
                + ACTIVE);
        
        connection.createStatement().executeQuery(INSERT_INTO_CUSTOMER
                + CUSTOMER_ID_002
                + "'Linda',"
                + "'Heiss',"
                + woman
                + "'14.05.1995',"
                + ADDRESS_ID_002
                + "'heisseschnitte@gamil.com',"
                + "'01766845207',"
                + ACTIVE);
        
        connection.createStatement().executeQuery(INSERT_INTO_CUSTOMER
                + CUSTOMER_ID_003
                + "'Dua',"
                + "'Lipa',"
                + woman
                + "'22.08.1995',"
                + ADDRESS_ID_003
                + "'onekissitonlytakes@gmail.com',"
                + "'01761445207',"
                + ACTIVE);
        
        connection.createStatement().executeQuery(INSERT_INTO_CUSTOMER
                + CUSTOMER_ID_004
                + "'Uwe',"
                + "'Lindenberg',"
                + man
                + "'22.10.1990',"
                + ADDRESS_ID_004
                + "'uwe@gmail.com',"
                + "'01761441207',"
                + ACTIVE);
        
        connection.createStatement().executeQuery(INSERT_INTO_CUSTOMER
                + CUSTOMER_ID_005
                + "'Yann',"
                + "'Sommer',"
                + man
                + "'17.12.1988',"
                + ADDRESS_ID_005
                + "'yannsommer@gmail.com',"
                + "'01761441407',"
                + ACTIVE);
        
        connection.createStatement().executeQuery(INSERT_INTO_CUSTOMER
                + CUSTOMER_ID_006
                + "'Leroy',"
                + "'Sane',"
                + man
                + "'11.01.1996',"
                + ADDRESS_ID_005
                + "'Leroy.S@gmail.com',"
                + "'01761441117',"
                + INACTIVE);
        
        return true;
        
    }
    

    // contains: -
    private static boolean product(Connection connection) throws SQLException {
        
        final String size1 = CHECKSTYLE_3;
        final String size2 = CHECKSTYLE_4;
        final String size3 = CHECKSTYLE_5;
        
        connection.createStatement().executeQuery("CREATE TABLE PRODUCTS ("
                + "articleCode varchar(13) PRIMARY KEY,"
                + "name varchar(255),"
                + "price_Euro INTEGER,"
                + "price_Cent INTEGER,"
                + "size INTEGER)");
        
        connection.createStatement().executeQuery(INSERT_INTO_PRODUCTS
                + PRODUCT_CODE_001
                + "'Samsung BD-H5500 3D Blu-ray-Player',"
                + "55,"
                + "45,"
                + size3);
        
        connection.createStatement().executeQuery(INSERT_INTO_PRODUCTS
                + PRODUCT_CODE_002
                + "'Apple TV MD199FD/A',"
                + "120,"
                + "80,"
                + size2);
        
        connection.createStatement().executeQuery(INSERT_INTO_PRODUCTS
                + PRODUCT_CODE_003
                + "'TomTom Start 25 M Europe Traffic',"
                + "99,"
                + "51,"
                + size2);
        
        connection.createStatement().executeQuery(INSERT_INTO_PRODUCTS
                + PRODUCT_CODE_004
                + "'LG 40UB800V 101 cm (40 Zoll) LED-Backlight-Fernseher',"
                + "125,"
                + "88,"
                + "8)");
        
        connection.createStatement().executeQuery(INSERT_INTO_PRODUCTS
                + PRODUCT_CODE_005
                + "'Gigaset C430 A Duo Dect-Schnurlostelefon mit Anrufbeantworter',"
                + "35,"
                + "23,"
                + size2);
        
        connection.createStatement().executeQuery(INSERT_INTO_PRODUCTS
                + PRODUCT_CODE_006
                + "'Ipow schwarz Selfie Stange',"
                + "25,"
                + "65,"
                + size1);

        return true;
        
    }
    
    
    // contains: product & warehouse
    private static boolean stock(Connection connection) throws SQLException {
        
        final String ammount1 = CHECKSTYLE_3; 
        final String ammount2 = CHECKSTYLE_4; 
        final String ammount5 = CHECKSTYLE_6; 
        
        connection.createStatement().executeQuery("CREATE TABLE STOCK ("
                + REFERENCE_WAREHOUSE
                + " bin INTEGER,"
                + REFERENCE_ARTICLECODE
                + " amount INTEGER,"
                + " constraint PK_STOCK PRIMARY KEY (number, bin))");
        
        connection.createStatement().executeQuery(INSERT_INTO_STOCK
                + WAREHOUSE_NUMBER_001
                + STOCK_BIN_001
                + PRODUCT_CODE_001
                + ammount1);
        
        connection.createStatement().executeQuery(INSERT_INTO_STOCK
                + WAREHOUSE_NUMBER_001
                + STOCK_BIN_002
                + PRODUCT_CODE_001
                + ammount1);
        
        connection.createStatement().executeQuery(INSERT_INTO_STOCK
                + WAREHOUSE_NUMBER_001
                + STOCK_BIN_003
                + PRODUCT_CODE_001
                + ammount1);
        
        connection.createStatement().executeQuery(INSERT_INTO_STOCK
                + WAREHOUSE_NUMBER_001
                + STOCK_BIN_004
                + PRODUCT_CODE_002
                + ammount2);
        
        connection.createStatement().executeQuery(INSERT_INTO_STOCK
                + WAREHOUSE_NUMBER_001
                + STOCK_BIN_005
                + PRODUCT_CODE_003
                + ammount2);
        
        connection.createStatement().executeQuery(INSERT_INTO_STOCK
                + WAREHOUSE_NUMBER_001
                + STOCK_BIN_006
                + PRODUCT_CODE_005
                + ammount2);
        
        connection.createStatement().executeQuery(INSERT_INTO_STOCK
                + WAREHOUSE_NUMBER_001
                + STOCK_BIN_007
                + PRODUCT_CODE_006
                + "4)");
        
        connection.createStatement().executeQuery(INSERT_INTO_STOCK
                + WAREHOUSE_NUMBER_002
                + STOCK_BIN_001
                + PRODUCT_CODE_004
                + ammount1);
        
        connection.createStatement().executeQuery(INSERT_INTO_STOCK
                + WAREHOUSE_NUMBER_002
                + STOCK_BIN_002
                + PRODUCT_CODE_004
                + ammount1);
        
        connection.createStatement().executeQuery(INSERT_INTO_STOCK
                + WAREHOUSE_NUMBER_002
                + STOCK_BIN_003
                + PRODUCT_CODE_003
                + ammount5);
        
        return true;
        
    }
    
    
    // contains: customer
    private static boolean orders(Connection connection) throws SQLException {
        
        String noReason = "'-',";
        
        connection.createStatement().executeQuery("CREATE TABLE ORDERS ("
                + "orderId varchar (14) PRIMARY KEY,"
                + REFERENCE_CUSTOMER
                + "date varchar (10),"
                + "timestamp varchar (10),"
                + "euro INTEGER,"
                + "cent INTEGER,"
                + "canceled varchar (5),"
                + "reason varchar (50),"
                + "delivered varchar (5))");

        connection.createStatement().executeQuery(INSERT_INTO_ORDERS
                + ORDERS_ID_001
                + CUSTOMER_ID_001
                + "'10.05.2023',"
                + "'10:12:43',"
                + "123,"
                + "66,"
                + NOT_CANCELED
                + noReason
                + NOT_DELIVERED);

        connection.createStatement().executeQuery(INSERT_INTO_ORDERS
                + ORDERS_ID_002
                + CUSTOMER_ID_001
                + "'11.05.2023',"
                + "'12:22:33',"
                + "456,"
                + "78,"
                + NOT_CANCELED
                + noReason
                + NOT_DELIVERED);

        connection.createStatement().executeQuery(INSERT_INTO_ORDERS
                + ORDERS_ID_003
                + CUSTOMER_ID_002
                + "'12.05.2023',"
                + "'09:20:03',"
                + "15,"
                + "50,"
                + NOT_CANCELED
                + noReason
                + NOT_DELIVERED);

        connection.createStatement().executeQuery(INSERT_INTO_ORDERS
                + ORDERS_ID_004
                + CUSTOMER_ID_002
                + "'13.05.2023',"
                + "'01:24:00',"
                + "675,"
                + "22,"
                + NOT_CANCELED
                + noReason
                + NOT_DELIVERED);
        
        connection.createStatement().executeQuery(INSERT_INTO_ORDERS
                + ORDERS_ID_005
                + CUSTOMER_ID_003
                + "'14.05.2023',"
                + "'16:12:53',"
                + "987,"
                + "19,"
                + CANCELED
                + "'Tipfehler',"
                + NOT_DELIVERED);
        
        connection.createStatement().executeQuery(INSERT_INTO_ORDERS
                + ORDERS_ID_006
                + CUSTOMER_ID_003
                + "'15.05.2023',"
                + "'07:32:13',"
                + "345,"
                + "12,"
                + NOT_CANCELED
                + noReason
                + DELIVERED);

        return true;
        
    }
    
    // contains: order & product
    private static boolean position(Connection connection) throws SQLException {
        
        final String ammount1 = CHECKSTYLE_2;
        final String ammount2 = STOCK_BIN_003;
        
        connection.createStatement().executeQuery("CREATE TABLE POSITION ("
                + "positionId varchar (17) PRIMARY KEY,"
                + REFERENCE_ORDER
                + REFERENCE_PRODUCT
                + "ammount INTEGER,"
                + "canceled varchar (5))");
        
        connection.createStatement().executeQuery(INSERT_INTO_POSITION
                + POSITION_ID_001
                + ORDERS_ID_001
                + PRODUCT_CODE_001
                + ammount1
                + NOT_CANCELED_POS);
        
        connection.createStatement().executeQuery(INSERT_INTO_POSITION
                + POSITION_ID_002
                + ORDERS_ID_001
                + PRODUCT_CODE_002
                + ammount2
                + NOT_CANCELED_POS);
        
        connection.createStatement().executeQuery(INSERT_INTO_POSITION
                + POSITION_ID_003
                + ORDERS_ID_002
                + PRODUCT_CODE_003
                + ammount1
                + NOT_CANCELED_POS);
        
        connection.createStatement().executeQuery(INSERT_INTO_POSITION
                + POSITION_ID_004
                + ORDERS_ID_002
                + PRODUCT_CODE_004
                + ammount2
                + NOT_CANCELED_POS);
        
        connection.createStatement().executeQuery(INSERT_INTO_POSITION
                + POSITION_ID_005
                + ORDERS_ID_003
                + PRODUCT_CODE_005
                + "'3',"
                + NOT_CANCELED_POS);
        
        connection.createStatement().executeQuery(INSERT_INTO_POSITION
                + POSITION_ID_006
                + ORDERS_ID_004
                + PRODUCT_CODE_001
                + ammount1
                + CANCELED_POS);
        
        return true;
        
    }
    
}