import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ContactManager {
    private static Connection conn;

    public static void main(String[] args) {
        try {
            // Connexion à SQLite
            conn = DriverManager.getConnection("jdbc:sqlite:contacts.db");
            createTable();

            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.println("\n1. Ajouter un contact");
                System.out.println("2. Lister les contacts");
                System.out.println("3. Supprimer un contact");
                System.out.println("4. Quitter");
                System.out.print("Choix : ");
                String choice = scanner.nextLine();

                if (choice.equals("1")) {
                    System.out.print("Nom : ");
                    String name = scanner.nextLine();
                    System.out.print("Téléphone : ");
                    String phone = scanner.nextLine();
                    addContact(name, phone);
                } else if (choice.equals("2")) {
                    listContacts();
                } else if (choice.equals("3")) {
                    System.out.print("ID du contact à supprimer : ");
                    String id = scanner.nextLine();
                    deleteContact(id);
                } else if (choice.equals("4")) {
                    break;
                } else {
                    System.out.println("Choix invalide.");
                }
            }
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void createTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS contacts (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT NOT NULL, phone TEXT NOT NULL)";
        conn.createStatement().execute(sql);
    }

    private static void addContact(String name, String phone) throws SQLException {
        String sql = "INSERT INTO contacts (name, phone) VALUES (?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, name);
        pstmt.setString(2, phone);
        pstmt.executeUpdate();
        System.out.println("Contact " + name + " ajouté.");
    }

    private static void listContacts() throws SQLException {
        String sql = "SELECT id, name, phone FROM contacts";
        ResultSet rs = conn.createStatement().executeQuery(sql);
        boolean hasContacts = false;
        while (rs.next()) {
            hasContacts = true;
            System.out.println("ID: " + rs.getInt("id") + ", Nom: " + rs.getString("name") + ", Téléphone: " + rs.getString("phone"));
        }
        if (!hasContacts) {
            System.out.println("Aucun contact.");
        }
    }

    private static void deleteContact(String id) throws SQLException {
        String sql = "DELETE FROM contacts WHERE id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, id);
        pstmt.executeUpdate();
        System.out.println("Contact ID " + id + " supprimé.");
    }
}
