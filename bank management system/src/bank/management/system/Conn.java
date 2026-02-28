
package bank;
import java.sql.*;

public class Conn {
    Connection c;
    Statement s;
    public Conn(){
        try{
            c = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem","root","12345");//connecting the database
            s = c.createStatement();
        }catch(Exception e){
            System.out.println(e);
        }
    }
    
}
