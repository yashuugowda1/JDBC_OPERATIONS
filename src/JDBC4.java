import java.sql.*;

// for inserting multiple data into sql

public class JDBC4 {
    static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3307/hospital";
        String username = "root";
        String password = "root";

        String sql = "update doctor set doc_name=?, doc_dept=? where doc_id=?";    // we are taking/importing queries from sql

        Connection con = DriverManager.getConnection(url, username, password);   // con is a object

        PreparedStatement st = con.prepareStatement(sql);    //use PreparedStatement for insertion because it faster, efficiency //st is an object

        st.setString(1, "sharpblade");
        st.setString(2, "my_dept");
        st.setInt(3, 4);

        int n = st.executeUpdate();
        System.out.println("data inserted successfully");

        st.close();

    }
}