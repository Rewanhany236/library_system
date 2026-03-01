import java.util.ArrayList;

public class Member {

    private int ID;
    private String name;
    private int borrowNumber=0;
    int maxBOOKS=5;

    private ArrayList<Book> borrowedBooks = new ArrayList<>();

    Member(int ID, String name){
        this.ID = ID;
        this.name = name;

    }
    public int getID() {return ID;}
    public String getName() {return name;}
    public int getBorrowNumber() {return borrowNumber;}
    public ArrayList<Book> getBorrowedBooks() {return borrowedBooks;}


    void borrowbook (Book book) {
        if(borrowNumber < maxBOOKS) {
            borrowNumber++;
            borrowedBooks.add(book);
            book.borrowBook();
        }
        else {
            System.out.println("You cannot borrow more than 5 books");
        }
    }
    void  returnbook (Book book) {
        if(borrowedBooks.contains(book)) {
            borrowNumber--;
            borrowedBooks.remove(book);
            book.returnBook();
        }
        else {
            System.out.println("Book is not borrowed");
        }
    }


}
