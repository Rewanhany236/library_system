import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(){
        ArrayList<Book> books = new ArrayList<>();
        ArrayList<Member> members = new ArrayList<>();

        Scanner input = new Scanner(System.in);
        //  Menu //
        int choice;
        do {

            System.out.println("*** Welcome to Library Management System ***");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Display Book info");
            System.out.println("4. View all Members");
            System.out.println("5. Borrow Book");
            System.out.println("6. Display Borrowed Books");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");
            System.out.println("Enter your choice: ");

            choice=input.nextInt();

            switch (choice){
                case 1 : {
                    System.out.println("Enter Book ID: ");
                    int ID = input.nextInt();
                    System.out.println("Enter Book Title: ");
                    String title = input.next();
                    System.out.println("Enter Book Author: ");
                    String author = input.next();
                    System.out.println("Enter Book Genre: ");
                    String genre = input.next();
                    Book book = new Book(ID, title, author, genre);
                    books.add(book);
                    break;
                }
                case 2 : {
                    System.out.println("Enter Member ID: ");
                    int ID = input.nextInt();
                    input.nextLine();
                    System.out.println("Enter Member Name: ");
                    String name = input.nextLine();

                    Member member = new Member(ID, name);
                    members.add(member);
                    break;
                }
                case 3 : {
                    System.out.println("Enter Book ID: ");
                    int ID = input.nextInt();
                    for(Book book: books) {
                        if(book.getID()==ID) {
                            book.displayInfo();
                        }
                    }
                    break;
                }
                case 4 : {
                    for(Member member: members) {
                        System.out.println(member.getName()+ " " + member.getID());
                    }
                    break;
                }
                case 5 : {
                    System.out.println("Enter Book ID: ");
                    int BID = input.nextInt();
                    System.out.println("Enter Member ID: ");
                    int MID = input.nextInt();
                    for (Book book: books) {
                        if (book.getID() == BID) {
                            for (Member member : members) {
                                if (member.getID() == MID) {
                                    if (book.isAvailable()) {
                                        member.borrowbook(book);

                                    }
                                }
                            }
                        }

                    }
                    break;
                }
                case 6 : {
                    System.out.println("Enter Member ID: ");
                    int MID = input.nextInt();
                    for(Member member: members) {
                        if(member.getID()==MID) {
                            for(Book book: member.getBorrowedBooks()) {
                                book.displayInfo();
                            }
                        }
                    }
                    break;
                }
                case 7 : {
                    System.out.println("Enter Book ID: ");
                    int BID = input.nextInt();
                    input.nextLine();
                    System.out.println("Enter Member ID: ");
                    int MID = input.nextInt();
                    for(Member member: members) {
                        if(member.getID()==MID) {
                            Book toReturn = null;
                            for(Book book : member.getBorrowedBooks()) {
                                if (book.getID() == BID) {
                                    toReturn = book;
                                    break;
                                }
                            }
                            if(toReturn != null) {
                                member.returnbook(toReturn);
                            }
                        }
                    }
                    break;
                }
                case 8 : {
                    System.out.println("Exiting...");
                    break;
                }
                default : {
                    System.out.println("Invalid choice");
                }

            }
        }while(choice!=8);

        input.close();

    }
}
