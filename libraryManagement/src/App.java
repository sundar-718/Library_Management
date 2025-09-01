import java.util.*;

import services.LibraryServices;
public class App {
    public static void main(String[] args) throws Exception {
       Scanner sc =new Scanner(System.in);
       LibraryServices ls=new LibraryServices();
       System.out.println(" Library Management System ");
       boolean condition=true;
       System.out.println("1.Add Books\n2.Search Book\n3.Add Members\n4.Issue Book\n5.Return Book\n6.View All Book\n7.View All members\n8.exit");
       do{
        System.out.println("-------------------------------------------");
        int choice=0;
        try {
            System.out.print("Enter the choice : ");
            choice=sc.nextInt();
        } catch (Exception e) {
            System.out.println("enter the valid input");
            condition=false;
        }
        
        switch (choice) {
            case 1:
                try {
                   System.out.print("Enter the book ID : ");
                    int id=sc.nextInt();sc.nextLine();
                    System.out.print("Enter the book name :");
                    String name=sc.nextLine();
                    System.out.print("Enter the author name :");
                    String author=sc.nextLine();
                    System.out.print("Enter the number of copies :");
                    int copies=sc.nextInt();
                    ls.addBooks(id,name,author,copies);
                    break; 
                } catch (Exception e) {
                    System.out.println("enter the valid input");
                }
                break;
                
            case 2:
                try {
                    System.out.println("Enter the book name or author : ");
                    String search=sc.next();
                    ls.searchBooks(search);
                    break;
                } catch (Exception e) {
                    System.out.println("enter the valid input");
                }
                
            case 3:
                try {
                    System.out.print("Enter the member ID : ");
                    int m_id=sc.nextInt();sc.nextLine();
                    System.out.print("Enter the member name : ");
                    String m_name=sc.nextLine();
                    System.out.print("Enter the  member email : ");
                    String email=sc.nextLine();
                    System.out.print("Enter the phone number : ");
                    long phone=sc.nextLong();
                    ls.addMembers(m_id,m_name,email,phone);
                    break;
                } catch (Exception e) {
                    System.out.println("enter the valid output");
                }
                
            case 4:
                try {
                    System.out.print("Enter the book ID : ");
                    int issue_id=sc.nextInt();
                    System.out.print("Enter the member ID : ");
                    int issue_mem_id=sc.nextInt();
                    ls.issueBooks(issue_id,issue_mem_id);
                    break;
                } catch (Exception e) {
                    System.out.println("enter the valid input");
                }
                
            case 5:
                try {
                    System.out.print("Enter the book ID : ");
                    int issue_id=sc.nextInt();
                    System.out.print("Enter the member ID : ");
                    int issue_mem_id=sc.nextInt();
                    ls.returnBooks(issue_id,issue_mem_id);
                    break;
                } catch (Exception e) {
                    System.out.println("enter the valid input");
                }
                

            case 6:
                ls.viewBooks();
                break;
            case 7:
                ls.viewMembers();
                break;
            case 8:
                condition=false;
                break;
        
            default:
                System.out.println("please enter the valid input between 1 to 8");
                break;
        }
       }
       while(condition); 
       sc.close();
    }
}
