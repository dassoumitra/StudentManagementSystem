import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection  {
    public static Connection getConnection() {
        Connection con = null;

        try{
            String url = "jdbc:mysql://localhost:3306/student_management";
            String user = "root";
            String password = "1234";

            con = DriverManager.getConnection(url, user, password);
            Statement st  = con.createStatement();
            //con.close();

        }
        catch (Exception e){
            System.out.println("Connection Failed! Check output console");
        }
    return con;
    }
}
