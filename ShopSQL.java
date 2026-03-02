/**
 * Project: Lab 3
 * Purpose Details: A Java application that connects to a MySQL database and performs CRUD operations on a customers table
 * Course: IST 242
 * Author: Krish Trivedi
 * Date Developed: 2/26/26
 * Last Date Changed: 3/1/26
 * Rev:
 */

//import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
//import java.util.Date;
import java.util.List;
import java.sql.Connection;
import java.sql.Date;

public class ShopSQL {

    /** The port link for connecting to the MySQL shop database. */
    private static final String JDBC_URL = "jdbc:mysql://127.0.0.1:3306/shop";

    /** The username for the MySQL database connection. */
    private static final String USERNAME = "root";

    /** The password for the MySQL database connection. */
    private static final String PASSWORD = "IST888IST888";

    public static void main(String[] args) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);

            // Create
            insertCustomer(connection, 1, "John", "Doe", 20, "123@hotmail.com", "(215)792-2434", "2006-01-20", "Male", true,11 );

            insertCustomer(connection, 2, "Stuart", "Little", 26, "stuart@yahoo.com","(484)767-6456","2000-02-14", "Male", false,537 );

            insertCustomer(connection, 3, "Kate", "Smith", 22, "kate@gmail.com","(267)646-1030","2003-04-24", "Female", false,2344 );

            insertCustomer(connection, 4, "Johnny", "Bravo", 45, "johnny@aol.com","(610)526-6021","1980-04-17", "Male", true,7135 );




            // Read
            List<Customer> customers = getAllCustomers(connection);
            for (Customer customer : customers) {
                System.out.println(customer.toString());
            }

            // Update
            updateCustomer(connection, 1, "Charlie");

            // Read again
            customers = getAllCustomers(connection);
            for (Customer customer : customers) {
                System.out.println(customer.toString());
            }

            // Delete
           deleteCustomer(connection, 1);

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     *
     * Inserts a new customer into the customers table.
     *
     * @param connection the active database connection
     * @param id the unique ID for the customer
     * @param firstName the customer's first name
     * @param lastName the customer's last name
     * @param age the customer's age
     * @param email the customer's email address
     * @param phoneNumber the customer's phone number
     * @param dateOfBirth the customer's date of birth in YYYY-MM-DD format
     * @param gender the customer's gender
     * @param newsletterSubscribed whether the customer is subscribed to the newsletter
     * @param loyaltyPoints the number of loyalty points the customer has
     * @throws SQLException if a database access error occurs
     */
    private static void insertCustomer(Connection connection, int id, String firstName, String lastName, int age, String email, String phoneNumber, String dateOfBirth, String gender, Boolean newsletterSubscribed, int loyaltyPoints) throws SQLException {
        String sql = "INSERT INTO customers (id, firstName, lastName, age, email, phoneNumber, dateOfBirth, gender, newsletterSubscribed, loyaltyPoints ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.setString(2, firstName);
            preparedStatement.setString(3, lastName);
            preparedStatement.setInt(4, age);
            preparedStatement.setString(5, email);
            preparedStatement.setString(6, phoneNumber);
            preparedStatement.setDate(7, Date.valueOf(dateOfBirth));
            preparedStatement.setString(8, gender);
            preparedStatement.setBoolean(9, newsletterSubscribed);
            preparedStatement.setInt(10, loyaltyPoints);
            preparedStatement.executeUpdate();
        }
    }

    /**
     *
     * Retrieves all customers from the customers table.
     *
     * @param connection the active database connection
     * @return a List of Customer objects representing all rows in the customers table
     * @throws SQLException if a database access error occurs
     */

    private static List<Customer> getAllCustomers(Connection connection) throws SQLException {
        List<Customer> customers = new ArrayList<>();
        String sql = "SELECT id, firstName, lastName, age, email, phoneNumber, dateOfBirth, gender, newsletterSubscribed, loyaltyPoints FROM customers";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql);
             ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String firstName = resultSet.getString("firstName");
                String lastName = resultSet.getString("lastName");
                int age = resultSet.getInt("age");
                String email = resultSet.getString("email");
                String phoneNumber = resultSet.getString("phoneNumber");
                Date dateOfBirth = resultSet.getDate("dateOfBirth");
                String gender = resultSet.getString("gender");
                Boolean newsletterSubscribed = resultSet.getBoolean("newsletterSubscribed");
                int loyaltyPoints = resultSet.getInt("loyaltyPoints");
                customers.add(new Customer(id, firstName, lastName, age, email, phoneNumber, dateOfBirth, gender, newsletterSubscribed, loyaltyPoints));
            }
        }
        return customers;
    }

    /**
     *
     * Updates the first name of an existing customer in the customers table.
     *
     * @param connection the active database connection
     * @param id the ID of the customer to update
     * @param newFirstName the new first name to set for the customer
     * @throws SQLException if a database access error occurs
     */
    private static void updateCustomer(Connection connection, int id, String newFirstName) throws SQLException {
        String sql = "UPDATE customers SET firstName = ? WHERE id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setString(1, newFirstName);
            preparedStatement.setInt(2, id);
            preparedStatement.executeUpdate();
        }
    }

    /**
     *
     * Deletes a customer from the customers table by their ID.
     *
     * @param connection the active database connection
     * @param id the ID of the customer to delete
     * @throws SQLException if a database access error occurs
     */
    private static void deleteCustomer(Connection connection, int id) throws SQLException {
        String sql = "DELETE FROM customers WHERE id = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
        }
    }
}

/**
 * Represents a customer in the shop database. Also, Stores all relevant personal and account information for a customer.
 */
class Customer {

    /** The unique identifier for the customer. */
    private int id;

    /** The customer's first name. */
    private String firstName;

    /** The customer's last name. */
    private String lastName;

    /** The customer's age. */
    private int age;

    /** The customer's email address. */
    private String email;

    /** The customer's phone number. */
    private String phoneNumber;

    /** The customer's date of birth. */
    private Date dateOfBirth;

    /** The customer's gender. */
    private String gender;

    /** Whether the customer is subscribed to the newsletter. */
    private boolean newsletterSubscribed;

    /** The number of loyalty points the customer has accumulated. */
    private int loyaltyPoints;

    /**
     *
     * Constructs a new Customer with all fields specified.
     *
     * @param id the unique ID for the customer
     * @param firstName the customer's first name
     * @param lastName the customer's last name
     * @param age the customer's age
     * @param email the customer's email address
     * @param phoneNumber the customer's phone number
     * @param dateOfBirth the customer's date of birth
     * @param gender the customer's gender
     * @param newsletterSubscribed whether the customer is subscribed to the newsletter
     * @param loyaltyPoints the number of loyalty points the customer has
     */
    public Customer(int id, String firstName, String lastName, int age, String email, String phoneNumber, Date dateOfBirth, String gender, boolean newsletterSubscribed, int loyaltyPoints) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.newsletterSubscribed = newsletterSubscribed;
        this.loyaltyPoints = loyaltyPoints;
    }

    /**
     *
     * Returns a string representation of the Customer object, displaying all fields and their values.
     *
     * @return a formatted string containing all customer details
     */
    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", dateOfBirth=" + dateOfBirth +
                ", gender='" + gender + '\'' +
                ", newsletterSubscribed=" + newsletterSubscribed +
                ", loyaltyPoints=" + loyaltyPoints +
                '}';
    }

}
