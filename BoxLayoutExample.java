import javax.swing.*;

public class BoxLayoutExample {
    public static void main(String[] args) {

        JFrame frame = new JFrame("JList with BoxLayout");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create JPanel with vertical BoxLayout
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Create a list containing at least five items
        String[] items = {
            "Java",
            "Python",
            "C++",
            "JavaScript",
            "Dart",
            "C#",
            "PHP",
            "Kotlin"
        };

        JList<String> list = new JList<>(items);
        list.setVisibleRowCount(5);

        // Make the list scrollable
        JScrollPane scrollPane = new JScrollPane(list);

        // Add components to the panel
        panel.add(new JLabel("Programming Languages"));
        panel.add(scrollPane);

        // Add panel to the frame
        frame.add(panel);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}