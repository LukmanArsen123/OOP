import java.sql.*;
import java.util.Date;

public class Inventory implements InventoryManagement{

    private Connection connection;

    public Inventory(Connection connection) {
        this.connection = connection;
    }

    public void addProductToInventory(String productName, double price, int quantityinstock, String supplierName, String address, int phoneNumber) {
        try {
            PreparedStatement productStatement = connection.prepareStatement("INSERT INTO product (productname, price, quantityinstock) VALUES (?, ?, ?) RETURNING productid, quantityinstock");
            productStatement.setString(1, productName);
            productStatement.setDouble(2, price);
            productStatement.setInt(3, quantityinstock);
            ResultSet productResultSet = productStatement.executeQuery();

            if (productResultSet.next()) {
                int productId = productResultSet.getInt(1);
                int quantityinstockData = productResultSet.getInt(2);

                PreparedStatement supplierStatement = connection.prepareStatement("INSERT INTO Supplier (supplierName, address, phoneNumber, productId) VALUES (?, ?, ?, ?) RETURNING supplierId");
                supplierStatement.setString(1, supplierName);
                supplierStatement.setString(2, address);
                supplierStatement.setInt(3, phoneNumber);
                supplierStatement.setInt(4, productId);
                ResultSet supplierResultSet = supplierStatement.executeQuery();

                if (supplierResultSet.next()) {
                    int supplierId = supplierResultSet.getInt(1);

                    PreparedStatement inventoryStatement = connection.prepareStatement("INSERT INTO inventory_ (productid, productname, quantityinstock, dateofreceipt, supplierid) VALUES (?, ?, ?, ?, ?)");
                    // init date
                    Date currentDate = new Date();
                    // convert date to sql
                    java.sql.Date sqlDate = new java.sql.Date(currentDate.getTime());

                    inventoryStatement.setInt(1, productId);
                    inventoryStatement.setString(2, productName);
                    inventoryStatement.setDouble(3, quantityinstockData);
                    inventoryStatement.setDate(4, sqlDate);
                    inventoryStatement.setInt(5, supplierId);
                    inventoryStatement.executeUpdate();
                }
            } else {
                System.out.println("Failed to retrieve productid.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void displayInventory() {
        try {
            if (connection != null) {
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery("SELECT * FROM inventory_");
                while (resultSet.next()) {
                    System.out.println("Inventory: " + resultSet.getString("productName") + ", Quantity In Stocks: " + resultSet.getInt("quantityinstock"));
                }
            } else {
                System.out.println("Connection to database is null.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}