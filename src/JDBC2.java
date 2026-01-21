import java.sql.*;

// for inserting data into sql
public class JDBC2 {
    static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3307/hospital";
        String username = "root";
        String password = "root";

        String sql = "insert into doctor(doc_id, doc_name, doc_dept)values(?,?,?)";    // we are taking/importing queries from sql

        Connection con = DriverManager.getConnection(url, username, password);   // con is a object
        PreparedStatement st = con.prepareStatement(sql);    //use PreparedStatement for insertion because it faster, efficiency //st is an object

            st.setInt(1, 5);
            st.setString(2, "pra");
            st.setString(3, "pulmonary");
            int n = st.executeUpdate();
            System.out.println(n);

        st.close();

    }
}

