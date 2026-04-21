import java.sql.*;

public class BookDAO {
    // Add Book
    public void addBook(Book book) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "INSERT INTO books (title, author, quantity, price) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setInt(3, book.getQuantity());
            ps.setDouble(4, book.getPrice());

            ps.executeUpdate();
            System.out.println("Book Added!");

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Books
    public void viewBooks() {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM books";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("id") + "\n" +
                                "Title: " + rs.getString("title") + "\n" +
                                "Author: " + rs.getString("author") + "\n" +
                                "Quantity: " + rs.getInt("quantity") + "\n" +
                                "Price: Rs. " + rs.getDouble("price") + "\n" +
                                "----------------------------");
            }

            conn.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Update Book
    public void updateBook(int id, int quantity) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "UPDATE books SET quantity=? WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, quantity);
            ps.setInt(2, id);

            ps.executeUpdate();
            System.out.println("Book Updated!");

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Book
    public void deleteBook(int id) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "DELETE FROM books WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);

            ps.executeUpdate();
            System.out.println("Book Deleted!");

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Search Book (Extra Feature)
    public void searchBook(String title) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM books WHERE title LIKE ?";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, "%" + title + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        "\n" +
                                "ID: " + rs.getInt("id") + "\n" +
                                "Title: " + rs.getString("title") + "\n" +
                                "Author: " + rs.getString("author") + "\n" +
                                "Quantity: " + rs.getInt("quantity") + "\n" + "Price: Rs. "
                                + rs.getDouble("price") + "\n" + "----------------------------");
            }

            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}