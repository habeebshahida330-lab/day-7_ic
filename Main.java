import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LibraryDAO dao = new LibraryDAO();

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Student Member");
            System.out.println("5. Register Faculty Member");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. Display Available Books");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int copies = sc.nextInt();

                    Book book = new Book(
                            id, name, author, copies);

                    dao.addBook(book);
                    break;

                case 2:
                    dao.displayBooks();
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();

                    Book found = dao.searchBook(searchId);

                    if (found != null) {
                        System.out.println("\nBook Found:");
                        System.out.println("ID: " + found.getBookId());
                        System.out.println("Name: " + found.getBookName());
                        System.out.println("Author: " + found.getAuthor());
                        System.out.println("Copies: "
                                + found.getAvailableCopies());
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Member ID: ");
                    int studentId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String studentName = sc.nextLine();

                    LibraryMember student =
                            new StudentMember(studentId, studentName);

                    dao.registerMember(student);
                    break;

                case 5:
                    System.out.print("Enter Member ID: ");
                    int facultyId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Faculty Name: ");
                    String facultyName = sc.nextLine();

                    LibraryMember faculty =
                            new FacultyMember(facultyId, facultyName);

                    dao.registerMember(faculty);
                    break;

                case 6:
                    System.out.print("Enter Book ID to Issue: ");
                    int issueId = sc.nextInt();

                    dao.issueBook(issueId);
                    break;

                case 7:
                    System.out.print("Enter Book ID to Return: ");
                    int returnId = sc.nextInt();

                    dao.returnBook(returnId);
                    break;

                case 8:
                    dao.displayAvailableBooks();
                    break;

                case 9:
                    System.out.println("Program ended.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}