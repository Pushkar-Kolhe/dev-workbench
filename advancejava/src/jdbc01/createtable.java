package jdbc01;
import java.sql.*;


public class createtable {
    public static void main(String[] args)
            throws ClassNotFoundException, SQLException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection connection =
                DriverManager.getConnection
                        (mysqlconstants.URL,mysqlconstants.USERNAME,mysqlconstants.PASSWORD);

        Statement statement = connection.createStatement();
        String query = "drop table appointments";
       /* String query =  "create table appointments(id int primary key auto_increment, name varchar(50), meeting_time datetime)";*/
        boolean execute = statement.execute(query);
        System.out.println("drop table appointments executed");
        connection.close();


    }
}
