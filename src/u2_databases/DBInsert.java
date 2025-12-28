package u2_databases;
import java.sql.*;
public class DBInsert {
    public static void Run(){
       Connection connection;
       try{
           Class.forName("com.mysql.cj.jdbc.Driver");
           connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/adv_java","root","");
           PreparedStatement statement = connection.prepareStatement("INSERT INTO authors (Name,Address) VALUES(?,?)");
           statement.setString(1,"Adam");
           statement.setString(2,"BTM");
           statement.executeUpdate();
       }catch(Exception e){
           e.printStackTrace();
       }
    }
}
