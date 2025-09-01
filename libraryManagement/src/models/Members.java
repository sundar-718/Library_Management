package models;

public class Members {
    public int member_id;
    public String name;
    public String email;
    public long phone;

    public Members(int member_id,String name,String email,long phone){
        this.member_id=member_id;
        this.name=name;
        this.email=email;
        this.phone=phone;
    }

}
