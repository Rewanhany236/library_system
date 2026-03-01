public class Book {
    private int ID;
    private String title;
    private String author;
    private String genre;
    private boolean isAvailable=true;


    Book(int ID, String title, String author, String genre){
        this.ID = ID;
        this.title = title;
        this.author = author;
        this.genre = genre;
    }

    public int getID() {return ID;}
    public String getTitle() {return title;}
    public String getAuthor() {return author;}
    public String getGenre() {return genre;}
    public boolean isAvailable() {return isAvailable;}

    public void borrowBook() {
        if(isAvailable) {
            System.out.println("Borrowed successfully");
            isAvailable = false;
        }
        else {
            System.out.println("Book is not available");
        }
    }
    public void returnBook() {
        if(!isAvailable) {
            System.out.println("Returned successfully");
            isAvailable = true;
        }
        else {
            System.out.println("Book is not borrowed");
        }
    }
    public void displayInfo() {
        System.out.println("ID: " + ID);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Genre: " + genre);
        System.out.println("Available: " + isAvailable);
    }



}
