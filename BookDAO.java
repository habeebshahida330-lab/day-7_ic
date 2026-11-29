 import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;

public class BookDAO {
    private Connection con;

    private ArrayList<Book> bookList = new ArrayList<>();
    private HashSet<String> authorSet = new HashSet<>();

    public BookDAO() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");

        con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/library_db",
            "root",
            "admin@123"
        );
    }

    // 1. Retrieve all books from MySQL
    public void loadBooks() throws SQLException {
        bookList.clear();
        authorSet.clear();

        String sql = "SELECT * FROM books";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            Book b = new Book(
                rs.getInt("book_id"),
                rs.getString("book_name"),
                rs.getString("author"),
                rs.getString("category"),
                rs.getInt("available_copies")
            );

            bookList.add(b);
            authorSet.add(b.getAuthor());
        }

        rs.close();
        st.close();
    }

    // 2. Display all books
    public void displayAllBooks() {
        System.out.println("\n----- ALL BOOKS -----");
        System.out.println("ID | Book Name | Author | Category | Copies");

        for (Book b : bookList) {
            b.displayBook();
        }
    }

    // 3. Display unique authors
    public void displayUniqueAuthors() {
        System.out.println("\n----- UNIQUE AUTHORS -----");

        for (String author : authorSet) {
            System.out.println(author);
        }
    }

    // 4. Search book using ID
    public void searchBook(int id) {
        boolean found = false;

        for (Book b : bookList) {
            if (b.getBookId() == id) {
                System.out.println("\nBook found:");
                b.displayBook();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Book ID not found.");
        }
    }

    // 5. Display books by category
    public void displayByCategory(String category) {
        System.out.println("\n----- BOOKS IN " + category + " -----");

        boolean found = false;

        for (Book b : bookList) {
            if (b.getCategory().equalsIgnoreCase(category)) {
                b.displayBook();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found in this category.");
        }
    }

    // 6. Update copies in MySQL and ArrayList
    public void updateCopies(int id, int copies) throws SQLException {
        String sql =
            "UPDATE books SET available_copies = ? WHERE book_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, copies);
        ps.setInt(2, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            for (Book b : bookList) {
                if (b.getBookId() == id) {
                    b.setAvailableCopies(copies);
                    break;
                }
            }

            System.out.println("Available copies updated.");
        } else {
            System.out.println("Book ID not found.");
        }

        ps.close();
    }

    // 7. Delete book from MySQL and ArrayList
    public void deleteBook(int id) throws SQLException {
        String sql = "DELETE FROM books WHERE book_id = ?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            bookList.removeIf(b -> b.getBookId() == id);

            // Rebuild authors so an author remains if
            // another book by the same author still exists.
            authorSet.clear();

            for (Book b : bookList) {
                authorSet.add(b.getAuthor());
            }

            System.out.println("Book deleted successfully.");
        } else {
            System.out.println("Book ID not found.");
        }

        ps.close();
    }

    // 8. Insert a new book into MySQL and collections
    public void insertBook(Book b) throws SQLException {
        String sql = "INSERT INTO books VALUES (?, ?, ?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, b.getBookId());
        ps.setString(2, b.getBookName());
        ps.setString(3, b.getAuthor());
        ps.setString(4, b.getCategory());
        ps.setInt(5, b.getAvailableCopies());

        ps.executeUpdate();

        bookList.add(b);
        authorSet.add(b.getAuthor());

        System.out.println("Book inserted successfully.");
        ps.close();
    }

    public void closeConnection() throws SQLException {
        if (con != null) {
            con.close();
        }
    }
} 
