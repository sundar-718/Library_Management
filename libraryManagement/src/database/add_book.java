package database;

import java.sql.*;

public class add_book {
    public static void add_b(int id,String title,String author,int copy){
        try {
            Connection con=Data_base.connect();
            String sql="insert into books values(?,?,?,?)";
            PreparedStatement addBooks=con.prepareStatement(sql);
            addBooks.setInt(1, id);
            addBooks.setString(2, title);
            addBooks.setString(3, author);
            addBooks.setInt(4, copy);
            addBooks.executeUpdate();
            con.close();
        } catch (Exception e) {
            System.out.println("unable to connect the database");
        }
        
    }
    public static void viewBooks(){
        try {
            Connection con=Data_base.connect();
            String sql="select * from books";
            Statement st=con.createStatement();
            ResultSet rt=st.executeQuery(sql);
            while(rt.next()){
                System.out.println(rt.getInt(1)+"\t"+rt.getString(2)+"\t"+rt.getString(3)+"\t"+rt.getInt(4));
            }        
        } catch (Exception e) {
            System.out.println("unable to fetch the data");
        }
        
    }

    public static void searchBooks(String search){
        try {
            Connection con=Data_base.connect();
            String sql="select book_id,title,author,copy from books where title=? or author=?"; 
            PreparedStatement ps=con.prepareStatement(sql);
            ps.setString(1, search);
            ps.setString(2, search);
            ResultSet rs=ps.executeQuery();
            rs.next();
             System.out.println("Book ID\tBook Name\tAuthor\tcopies");
            System.out.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getString(3)+"\t"+rs.getInt(4));
        } catch (Exception e) {
            System.out.println("unable to found the book");
        }
    }
}
