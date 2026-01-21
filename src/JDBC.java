import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
                                      // for fetching data from sql
public class JDBC {
    static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3307/hospital";
        String username = "root";
        String password = "root";

        String sql = "select * from doctor";    // we are taking/importing queries from sql

        Connection con = DriverManager.getConnection(url, username, password);   // con is a object

        Statement st = con.createStatement();    //st is a object

        ResultSet rs = st.executeQuery("select * from doctor");

        while (rs.next()) {
            int id = rs.getInt(1);
            String name = rs.getString(2);
            String dept = rs.getString(3);

            System.out.println(id + " " + name + " " + dept);
        }

        st.close();

    }
}
