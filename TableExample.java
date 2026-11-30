import javax.swing.*;

public class TableExample {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Table");

        String[] columns = {"Roll No.", "Name", "Marks"};

        String[][] data = {
            {"101", "Aman", "85"},
            {"102", "Simran", "90"},
            {"103", "Raj", "78"}
        };

        // Create JTable using 2D data array and column names
        JTable table = new JTable(data, columns);

        // Wrap JTable in JScrollPane to display column headers
        JScrollPane scrollPane = new JScrollPane(table);

        frame.add(scrollPane);

        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}