package models;

public class Books {
    public int book_id;
    public String title;
    public String author_name;
    public int copy;

    public Books(int book_id,String title,String author_name,int copy){
        this.book_id=book_id;
        this.title=title;
        this.author_name=author_name;
        this.copy=copy;
    }
}
