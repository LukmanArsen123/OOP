import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Supplier implements SupplierManagement{
    private Connection connection;

    public Supplier(Connection connection) {
        this.connection = connection;
    }

    public void displaySupplier(String supplierName) {
        try {
            if (connection != null) {
                PreparedStatement statement = connection.prepareStatement("SELECT * FROM Supplier WHERE supplierName = ?");
                statement.setString(1, supplierName); // Set the supplierName parameter
                ResultSet resultSet = statement.executeQuery();
                while (resultSet.next()) {
                    // Retrieve and display data from the result set
                    System.out.println("Supplier Name: " + resultSet.getString("supplierName") +
                            ", Address: " + resultSet.getString("address") +
                            ", Phone Number: " + resultSet.getString("phoneNumber"));
                }
            } else {
                System.out.println("Connection to database is null.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}