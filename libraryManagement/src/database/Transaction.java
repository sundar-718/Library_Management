package database;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDateTime;


public class Transaction {

    public static void issue(int book_id,int member_id){
        try {
            Connection con=Data_base.connect();
            String sql = "select count(*) from members where member_id=?";
            PreparedStatement st=con.prepareStatement(sql);
            st.setInt(1, member_id);
            ResultSet rs=st.executeQuery();
            rs.next();
            if(rs.getInt(1)==1){
                String sql2 ="insert into transactions(book_id,member_id,issued_date) values(?,?,?)";
                PreparedStatement st1=con.prepareStatement(sql2);
                LocalDateTime ld=LocalDateTime.now();
                Timestamp t=Timestamp.valueOf(ld);
                st1.setInt(1, book_id);
                st1.setInt(2, member_id);
                st1.setTimestamp(3, t);
                st1.executeUpdate();
                System.out.println("Book issued succesfully");
            }
            else{
                System.out.println("your not a member");
            }
            
        } catch (Exception e) {
            System.out.println("unable to connect the database");
        }
    }

    public static void returns(int book_id,int member_id){
        try {
            Connection con=Data_base.connect();
            String sql="update transactions set return_date=? where member_id=? and book_id=?";
            PreparedStatement ps=con.prepareStatement(sql);
            LocalDateTime ld=LocalDateTime.now();
            Timestamp t=Timestamp.valueOf(ld);
            ps.setTimestamp(1, t);
            ps.setInt(2, member_id);
            ps.setInt(3, book_id);
            ps.executeUpdate();
            System.out.println("Book returned successfully");
        } catch (Exception e) {
            System.out.println("Unable to connect the database");
        }
    }
}
