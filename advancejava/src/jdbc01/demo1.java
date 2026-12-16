package jdbc01;
import java.sql.*;

public class demo1 {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        String url = "jdbc:mysql://localhost:3306/studentdata";
        String username = "root";
        String password = "pushkar07";
        Connection connection = DriverManager.getConnection(url, username, password);
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery("select * from students");

        while (resultSet.next()) {
          /*
            resultSet.getInt(1);
            resultSet.getString(2);
            resultSet.getString(3);
            */

            int id = resultSet.getInt(1);
            String name = resultSet.getString(2);
            System.out.println("ID :-" + id + " Name :- " + name);
        }
        connection.close();
    }
}
