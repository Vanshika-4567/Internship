package university.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Connection1 {
    private static final String url="jdbc:mysql://localhost:3307/universitymanagement";
    private static final String username="root";
    private static final String password="1234";
    Connection connection;
    Statement statement;

    Connection1(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            connection= DriverManager.getConnection(url, username, password);
            statement=connection.createStatement();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }



    }
}
