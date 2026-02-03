import java.sql.Connection;
import java.util.Scanner;

public class Choose {
    private Scanner scanner = new Scanner(System.in);
    DatabaseConnection databaseConnection = new DatabaseConnection("jdbc:postgresql://localhost:5432/postgres", "postgres", "130505");
    Connection connection = databaseConnection.connect();
    Inventory inventory = new Inventory(connection);
    Product product = new Product(connection);
    Supplier supplier = new Supplier(connection);

    public void start() {
        while (true) {
            System.out.println("\n1. Add Product to Inventory");
            System.out.println("2. Display Available Products");
            System.out.println("3. Delete Product from Inventory");
            System.out.println("4. Place Order");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Product name: ");
                    String newProductName = scanner.nextLine();
                    System.out.print("Enter Product price: $");
                    double newProductPrice = scanner.nextDouble();
                    System.out.print("Enter Quantity in Stock: ");
                    int quantityInStock = scanner.nextInt();

                    // Consume the newline character
                    scanner.nextLine();

                    System.out.print("Enter supplier Name: ");
                    String supplierName = scanner.nextLine();
                    System.out.print("Enter phone number: ");
                    int phoneNumber = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline character
                    System.out.print("Enter address: ");
                    String address = scanner.nextLine();
                    inventory.addProductToInventory(newProductName,newProductPrice, quantityInStock, supplierName, address, phoneNumber);
                    break;
                case 2:
                    inventory.displayInventory();
                    break;
                case 3:
                    System.out.print("Enter product name to delete: ");
                    String productToDelete = scanner.nextLine();
                    product.deleteProductFromInventory(productToDelete);
                    break;
                case 4:
                    System.out.print("Enter supplier name: ");
                    String supplierName1 = scanner.nextLine();
                    supplier.displaySupplier(supplierName1);
                    break;
                case 5:
                    System.out.println("Exiting from Inventory. Thank you!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 5.");
            }
        }
    }


    private void exit() {
        System.out.println("Exiting from Inventory. Thank you!");
        scanner.close();
        System.exit(0);
    }
}
