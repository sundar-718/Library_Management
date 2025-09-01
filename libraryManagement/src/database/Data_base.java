package database;
import java.sql.*;
public class Data_base {

    public static final String url="jdbc:mysql://localhost:3306/libraryManagement";
    public static final String username="root";
    public static final String password="Sundar@1234";

    

    public static Connection connect() throws Exception{
        return DriverManager.getConnection(url, username, password);  
    }
}
