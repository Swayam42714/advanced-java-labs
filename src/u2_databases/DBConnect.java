package u2_databases;

import java.sql.*;
public class DBConnect{
    public static void Run() {
        Connection connection = null;
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            // Establish connection
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/adv_java", "root", ""
            );
            // Create statement
            Statement statement = connection.createStatement();
            // Execute query
            ResultSet resultSet = statement.executeQuery("SELECT * FROM authors");
            //
            // Process results
            while (resultSet.next()) {
                String name = resultSet.getString("Name");
                int id = resultSet.getInt("Id");
                String address = resultSet.getString("Address");

                System.out.println("Name: " + name + "Id: " + id +"Address: "+address);
            }
            // Close resources
            resultSet.close();
            statement.close();
            connection.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}