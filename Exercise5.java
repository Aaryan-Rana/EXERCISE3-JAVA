//CREATE A BOOK CLASS WITH TITLE, AUTHOR, AND PRICE. INITIALIZE ALL FIELDS USING PARAMETERIZED CONSTRUCTOR AND DISPLAY DETAILS.

public class Exercise5 {
    public static void main(String[] args) {
        book obj = new book("The Atomic Habits", "James Clear", 499.99);
        obj.display();
    }

}

class book {
    String title;
    String author;
    double price = 499.99;

    book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void display() {
        System.out.println("Title of the book is: " + title + "\nAuthor of the book is: " + author
                + "\nPrice of the book is: " + price);
    }
}
