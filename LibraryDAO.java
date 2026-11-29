import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LibraryDAO {

    // 1. Insert book
    public void addBook(Book book) {

        String query = "INSERT INTO books "
                + "(bookId, bookName, author, availableCopies) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, book.getBookId());
            ps.setString(2, book.getBookName());
            ps.setString(3, book.getAuthor());
            ps.setInt(4, book.getAvailableCopies());

            ps.executeUpdate();

            System.out.println("Book added successfully!");

        } catch (SQLException e) {
            System.out.println("Add book error: " + e.getMessage());
        }
    }

    // 2. Display all books
    public void displayBooks() {

        String query = "SELECT * FROM books";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- All Books ---");

            while (rs.next()) {
                displayBook(rs);
            }

        } catch (SQLException e) {
            System.out.println("Display error: " + e.getMessage());
        }
    }

    // 3. Search book by ID
    public Book searchBook(int bookId) {

        String query = "SELECT * FROM books WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Book(
                            rs.getInt("bookId"),
                            rs.getString("bookName"),
                            rs.getString("author"),
                            rs.getInt("availableCopies")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Search error: " + e.getMessage());
        }

        return null;
    }

    // 4. Register member
    public void registerMember(LibraryMember member) {

        String query = "INSERT INTO members "
                + "(memberId, memberName, memberType) "
                + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, member.getMemberId());
            ps.setString(2, member.getMemberName());
            ps.setString(3, member.getMemberType());

            ps.executeUpdate();

            System.out.println("Member registered successfully!");
            System.out.println("Borrow limit: "
                    + member.calculateBorrowLimit());

        } catch (SQLException e) {
            System.out.println("Register error: " + e.getMessage());
        }
    }

    // 5. Issue book
    public void issueBook(int bookId) {

        String query = "UPDATE books "
                + "SET availableCopies = availableCopies - 1 "
                + "WHERE bookId = ? AND availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book issued successfully!");
            } else {
                System.out.println("Book not found or no copies available.");
            }

        } catch (SQLException e) {
            System.out.println("Issue error: " + e.getMessage());
        }
    }

    // 6. Return book
    public void returnBook(int bookId) {

        String query = "UPDATE books "
                + "SET availableCopies = availableCopies + 1 "
                + "WHERE bookId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, bookId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Book returned successfully!");
            } else {
                System.out.println("Book ID not found.");
            }

        } catch (SQLException e) {
            System.out.println("Return error: " + e.getMessage());
        }
    }

    // 7. Display available books
    public void displayAvailableBooks() {

        String query = "SELECT * FROM books "
                + "WHERE availableCopies > 0";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n--- Available Books ---");

            while (rs.next()) {
                displayBook(rs);
            }

        } catch (SQLException e) {
            System.out.println("Available books error: "
                    + e.getMessage());
        }
    }

    // Display one book
    private void displayBook(ResultSet rs)
            throws SQLException {

        System.out.println("Book ID: "
                + rs.getInt("bookId"));

        System.out.println("Book Name: "
                + rs.getString("bookName"));

        System.out.println("Author: "
                + rs.getString("author"));

        System.out.println("Available Copies: "
                + rs.getInt("availableCopies"));

        System.out.println("----------------------");
    }
}