public class LibraryManagement {
    public static void main(String[] args) {
        BookDAO dao = null;

        try {
            dao = new BookDAO();

            // Retrieve books from MySQL
            dao.loadBooks();

            // Display all books
            dao.displayAllBooks();

            // Display unique authors
            dao.displayUniqueAuthors();

            // Search book by ID
            dao.searchBook(102);
            dao.searchBook(999);

            // Display books by category
            dao.displayByCategory("Programming");

            // Update available copies
            dao.updateCopies(103, 10);

            // Display books after update
            dao.displayAllBooks();

            // Insert a new book
            Book newBook = new Book(
                106,
                "C Programming",
                "Dennis Ritchie",
                "Programming",
                7
            );

            dao.insertBook(newBook);

            // Display after insertion
            dao.displayAllBooks();

            // Delete a book
            dao.deleteBook(104);

            // Display after deletion
            dao.displayAllBooks();

            // Display updated unique authors
            dao.displayUniqueAuthors();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (dao != null) {
                    dao.closeConnection();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}