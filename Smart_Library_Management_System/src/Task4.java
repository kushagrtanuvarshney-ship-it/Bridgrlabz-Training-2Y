public class Task4 {

    // Book class
    static class Book {
        int bookId;
        String title;

        Book(int bookId, String title) {
            this.bookId = bookId;
            this.title = title;
        }

        public String toString() {
            return "[" + bookId + "] " + title;
        }
    }

    // Stack class
    static class ReturnStack {

        Book[] stack;
        int top;
        int capacity;

        ReturnStack(int capacity) {
            this.capacity = capacity;
            stack = new Book[capacity];
            top = -1;
        }

        // Push: Add book
        public void push(Book book) {

            if (top == capacity - 1) {
                System.out.println("Stack is Full!");
                return;
            }

            top++;
            stack[top] = book;

            System.out.println("Returned: " + book);
        }

        // Pop: Remove top book
        public Book pop() {

            if (top == -1) {
                System.out.println("Stack is Empty!");
                return null;
            }

            Book book = stack[top];
            top--;

            return book;
        }

        // Peek: Show top book
        public Book peek() {

            if (top == -1) {
                return null;
            }

            return stack[top];
        }

        // Display stack
        public void display() {

            System.out.println("\nReturn Drop Box:");

            if (top == -1) {
                System.out.println("No books in stack.");
                return;
            }

            for (int i = top; i >= 0; i--) {
                System.out.println(stack[i]);
            }
        }
    }

    public static void main(String[] args) {

        ReturnStack returnBox = new ReturnStack(5);

        // Returning books
        Book b1 = new Book(101, "Java Basics");
        Book b2 = new Book(102, "Data Structures");
        Book b3 = new Book(103, "Python Guide");

        returnBox.push(b1);
        returnBox.push(b2);
        returnBox.push(b3);

        // Display stack
        returnBox.display();

        // Peek top book
        System.out.println("\nTop Book: " + returnBox.peek());

        // Process returned books
        System.out.println("\nProcessing Returns:");

        System.out.println("Processed: " + returnBox.pop());
        System.out.println("Processed: " + returnBox.pop());

        // Display after processing
        returnBox.display();
    }
}