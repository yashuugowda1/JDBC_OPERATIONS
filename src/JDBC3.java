import java.sql.*;

// for inserting multiple data into sql

public class JDBC3 {
    static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3307/hospital";
        String username = "root";
        String password = "root";

        String sql = "insert into doctor(doc_id, doc_name, doc_dept)values(?,?,?)";    // we are taking/importing queries from sql

        Connection con = DriverManager.getConnection(url, username, password);   // con is a object

        PreparedStatement st = con.prepareStatement(sql);    //use PreparedStatement for insertion because it faster, efficiency //st is an object
        int[] id={10,11,12,13};
        String[] name ={"shiva","adarsh","anas","dragon"};
        String[] dept= {"physician","dentist","asst dentist","anesthesia"};

        for (int i=0; i<id.length;i++) {

            st.setInt(1, id[i]);
            st.setString(2, name[i]);
            st.setString(3, dept[i]);
            int n = st.executeUpdate();
            System.out.println("data inserted successfully");

        }
        st.close();

    }
}

