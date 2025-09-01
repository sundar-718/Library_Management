package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.sql.Statement;

public class add_member {
    public static void add_m(int id,String name,String email,long phone){
        try {
            Connection con=Data_base.connect();
            String sql="insert into members values(?,?,?,?)";
            PreparedStatement addBooks=con.prepareStatement(sql);
            addBooks.setInt(1, id);
            addBooks.setString(2, name);
            addBooks.setString(3, email);
            addBooks.setLong(4, phone);
            addBooks.executeUpdate();
            con.close();
        } catch (Exception e) {
            System.out.println("unable to connect the database");
        }
    }

    public static void viewMembers(){
        try {
            Connection con=Data_base.connect();
            String sql="select * from members";
            Statement st=con.createStatement();
            ResultSet rt=st.executeQuery(sql);
            while(rt.next()){
                System.out.println(rt.getInt(1)+"\t"+rt.getString(2)+"\t"+rt.getString(3)+"\t"+rt.getLong(4));
            }        
        } catch (Exception e) {
            System.out.println("unable to fetch the data");
        }
        
    }
}
