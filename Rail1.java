import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class RailwayManagement extends JFrame {

    JTextField nameField, ageField, trainIdField;
    JTextArea displayArea;

    public RailwayManagement() {
        setTitle("Railway Management System");
        setSize(500, 400);
        setLayout(new FlowLayout());

        add(new JLabel("Passenger Name:"));
        nameField = new JTextField(10);
        add(nameField);

        add(new JLabel("Age:"));
        ageField = new JTextField(5);
        add(ageField);

        add(new JLabel("Train ID:"));
        trainIdField = new JTextField(5);
        add(trainIdField);

        JButton bookBtn = new JButton("Book Ticket");
        JButton viewBtn = new JButton("View Trains");

        add(bookBtn);
        add(viewBtn);

        displayArea = new JTextArea(10, 40);
        add(new JScrollPane(displayArea));

        bookBtn.addActionListener(e -> bookTicket());
        viewBtn.addActionListener(e -> viewTrains());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void bookTicket() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO passengers(name, age, train_id) VALUES(?,?,?)"
            );
            ps.setString(1, nameField.getText());
            ps.setInt(2, Integer.parseInt(ageField.getText()));
            ps.setInt(3, Integer.parseInt(trainIdField.getText()));
            ps.executeUpdate();

            displayArea.setText("Ticket Booked Successfully!");
        } catch (Exception ex) {
            displayArea.setText("Error booking ticket");
        }
    }

    void viewTrains() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM trains");

            displayArea.setText("");
            while (rs.next()) {
                displayArea.append(
                    rs.getInt("train_id") + " | " +
                    rs.getString("train_name") + " | " +
                    rs.getString("source") + " → " +
                    rs.getString("destination") + "\n"
                );
            }
        } catch (Exception ex) {
            displayArea.setText("Error fetching trains");
        }
    }

    public static void main(String[] args) {
        new RailwayManagement();
    }
}
