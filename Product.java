import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Product implements ProductManagement{

    private Connection connection;

    public Product(Connection connection) {
        this.connection = connection;
    }

    public void deleteProductFromInventory(String productName) {
        try {
            PreparedStatement statement = connection.prepareStatement("DELETE FROM inventory_ WHERE productName = ?");
            statement.setString(1, productName);
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Deleted " + productName + " from inventory.");
            } else {
                System.out.println(productName + " not found in inventory.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}