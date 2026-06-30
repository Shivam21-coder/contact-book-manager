import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContactBook book = new ContactBook();
        boolean running = true;
        while (running) {
            System.out.println("\n=============== CONTACT BOOK MENU ============");
            System.out.println("1. Add contact");
            System.out.println("2. View all contacts");
            System.out.println("3. search contact");
            System.out.println("4. update contact");
            System.out.println("5. delete contact");
            System.out.println("6. Exit");
            System.out.println("choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch ((choice)) {
                case 1:
                    System.out.println("Name: ");
                    String name = sc.nextLine();
                    System.out.println("Phone: ");
                    String phone = sc.nextLine();
                    System.out.println("E mail: ");
                    String email = sc.nextLine();
                    book.addContact(new Contact(name,phone,email));
                    break;
                    case 2: 
                    book.viewallcontacts();
                    break;
                    case 3 : 
                    System.out.println("Enter name to search: ");
                    book.searchContact(sc.nextLine());
                    break;
                    case 4: 
                    System.out.println("Enter name to update: ");
                    String updatename = sc.nextLine();
                    System.out.println("New phone: ");
                    String newphone = sc.nextLine();
                    System.out.println("new email: ");
                    String newemail = sc.nextLine();
                    book.updateContact(updatename, newphone, newemail);
                     break;
                     case 5:
                         System.out.println("Enter name to delete: ");
                         book.deleteContact(sc.nextLine()); 
                        break;
                    case 6: 
                    System.out.println("goodbye!");
                    running = false;
                    break;
                    default:
                        System.out.println("Invalid choice");
                    break;
            }
        }
        sc.close();
    }
}