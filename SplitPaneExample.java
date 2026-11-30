import javax.swing.*;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;

public class SplitPaneExample extends JFrame {

    public SplitPaneExample() {
        setTitle("JSplitPane Example");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create root and child nodes for JTree
        DefaultMutableTreeNode root =
                new DefaultMutableTreeNode("College");

        DefaultMutableTreeNode academics =
                new DefaultMutableTreeNode("Academics");

        DefaultMutableTreeNode administration =
                new DefaultMutableTreeNode("Administration");

        root.add(academics);
        root.add(administration);

        JTree tree = new JTree(root);
        JScrollPane treeScrollPane = new JScrollPane(tree);

        // Create the first tab panel
        JPanel panel1 = new JPanel();
        panel1.add(new JLabel("Welcome to the Home Panel"));

        // Create the second tab panel
        JPanel panel2 = new JPanel();
        panel2.add(new JLabel("Welcome to the Settings Panel"));

        // Create tabbed pane
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Home", panel1);
        tabbedPane.addTab("Settings", panel2);

        // Divide the window into left and right sections
        JSplitPane splitPane = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                treeScrollPane,
                tabbedPane
        );

        splitPane.setDividerLocation(200);
        splitPane.setResizeWeight(0.33);

        add(splitPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SplitPaneExample frame = new SplitPaneExample();
            frame.setVisible(true);
        });
    }
}