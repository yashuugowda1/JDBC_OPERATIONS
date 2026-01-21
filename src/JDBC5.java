import java.sql.*;

// for inserting multiple data into sql

public class JDBC5 {
    static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3307/hospital";
        String username = "root";
        String password = "root";

        String sql = "delete from doctor where doc_id=?";    // we are taking/importing queries from sql

        Connection con = DriverManager.getConnection(url, username, password);   // con is a object

        PreparedStatement st = con.prepareStatement(sql);    //use PreparedStatement for insertion because it faster, efficiency //st is an object

//        st.setString(1, "sharpblade");
//        st.setString(2, "my_dept");
        st.setInt(1, 13);

        int n = st.executeUpdate();
        System.out.println("data deleted successfully");

        st.close();

    }
}