public class Contact {
    private String name;
    private String phone;
    private String email;

    public Contact(String name,String phone,String email){
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
    public String getname() {return name;}
    public String getphone() {return phone;}
    public String getemail() { return email;}
    public void setphone(String phone) { this.phone = phone;}
    public void setemail(String email) {this.email = email;}
    @Override
    public String toString() {
        return name + phone + email;
    }
    public int getName(Contact c) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getName'");
    }
}