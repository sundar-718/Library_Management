package services;


import database.*;
import models.Books;
import models.Members;

public class LibraryServices {

    // ArrayList<Books> book_details=new ArrayList<>();
    // ArrayList<Members> member_details=new ArrayList<>();

    public void addBooks(int id,String name,String author,int copies){
        Books book=new Books(id,name,author,copies);
        // book_details.add(book);
        add_book.add_b(book.book_id,book.title,book.author_name,book.copy);
        System.out.println("Book is added sucessfully");
    }

    public void addMembers(int m_id,String m_name,String email,long phone){
        Members mem=new Members(m_id, m_name, email,phone);
        // member_details.add(mem);
        add_member.add_m(mem.member_id,mem.name,mem.email,mem.phone);
        System.out.println("Member is added sucessfully");
    }

    public void viewBooks(){
        System.out.println("Book List");
        System.out.println("Book ID\tBook Name\tAuthor\tcopies");
        add_book.viewBooks();
    }

    public void viewMembers(){
        System.out.println("member List");
        System.out.println("Member ID\tName\tEmail\tPhone");
        add_member.viewMembers();
    }

    public void issueBooks(int issue_id,int issue_mem_id){
        Transaction.issue(issue_id,issue_mem_id);
    }

    public void returnBooks(int issue_id,int issue_mem_id){
        Transaction.returns(issue_id, issue_mem_id);
    }
    public void searchBooks(String search){
        add_book.searchBooks(search);
    }
}
