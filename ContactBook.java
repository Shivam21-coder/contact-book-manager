import java.util.ArrayList;
public class ContactBook {
    private ArrayList<Contact> contacts = new ArrayList<>();
    public void addContact(Contact c){
        contacts.add(c);
        System.out.println("contact added: " + c.getname());
    }
    public void viewallcontacts() {
        if (contacts.isEmpty()) {
            System.out.println("no contacts found. ");
            return ;
        }
        System.out.println("\n========= All contacts ===========");
        for (int i = 0; i<contacts.size();i++){
            System.out.println((i+1)   +   "." +  contacts.get(i));
        }
    }
    private Contact findContact(String name) {
        for(Contact c : contacts) {
            if (c.getname().equalsIgnoreCase(name)){
                return c;
            }
        }
        return null;
    } 
    public void searchContact(String  name){
        Contact c = findContact(name);
        if(c != null) System.out.println("Found: " + c);
        else System.out.println("Contact not found: " + name);
    }
    public void updateContact(String name,String newphone,String newemail){
        Contact c = findContact(name);
        if (c != null) {
            c.setphone(newphone);
            c.setemail(newemail);
            System.out.println("updated: " + c);

        }else {
            System.out.println("Contact not found: " + name);
        }
    }
public void deleteContact(String name) {
    Contact c = findContact(name);
    if(c != null ){
        contacts.remove(c);
        System.out.println("Deleted: " + name);
    }else {
        System.out.println(" contact not  found" + name);
    }
}
}