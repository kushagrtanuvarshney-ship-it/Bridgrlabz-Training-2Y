public class Task2 {

    // Book class
    static class Book {
        int bookId;
        String title;
        String author;
        double price;

        Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        public String toString() {
            return "[" + bookId + "] " + title +
                    " (Rs. " + price + ")";
        }
    }

    // BookNode class
    static class BookNode {
        Book data;
        BookNode next;

        BookNode(Book data) {
            this.data = data;
            this.next = null;
        }
    }

    // Task 2: Recursive Search
    public static int searchByTitleRecursive(BookNode head, String query) {

        // Base Case
        if (head == null) {
            return 0;
        }

        int count = 0;

        // Check title
        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {

            System.out.println("Found: " + head.data);
            count = 1;
        }

        // Recursive Call
        return count + searchByTitleRecursive(head.next, query);
    }

    public static void main(String[] args) {

        // Creating Books
        Book b1 = new Book(101, "Data Structures", "Mark", 400);
        Book b2 = new Book(102, "Java Basics", "James", 300);
        Book b3 = new Book(103, "Python Guide", "Guido", 600);
        Book b4 = new Book(104, "Database Systems", "Raghu", 500);
        Book b5 = new Book(105, "Computer Networks", "Andrew", 700);

        // Creating Linked List
        BookNode head = new BookNode(b1);

        head.next = new BookNode(b2);
        head.next.next = new BookNode(b3);
        head.next.next.next = new BookNode(b4);
        head.next.next.next.next = new BookNode(b5);

        // Search
        String query = "data";

        System.out.println("Recursive Search Results for '" + query + "':");

        int count = searchByTitleRecursive(head, query);

        System.out.println("Total Matches Found: " + count);
    }
}