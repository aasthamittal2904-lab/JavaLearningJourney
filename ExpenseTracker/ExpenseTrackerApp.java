import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.awt.Color;

public class ExpenseTrackerApp {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("EXPENSE TRACKER");

            frame.setSize(500, 400);

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.setLocationRelativeTo(null);

            frame.setVisible(true);

            // Creating JPanel
            JPanel panel = new JPanel();

            // Setting panel background color
            panel.setBackground(new Color(255, 240, 245));

            // Setting Layout Manager
            panel.setLayout(new GridLayout(1, 3, 15, 15));


            // Creating JLabel
            JLabel label = new JLabel("Welcome to Expense Tracker!");
            label.setText("My Expense Dashboard");
            label.setForeground(Color.black);

            // Creating JButton
            JButton button = new JButton("Add Expense");
            button.setText("Save Expense");
            button.setEnabled(false);
            button.setEnabled(true);
            JButton HistoryButton = new JButton("View History ");


            // Adding JLabel to JPanel
            panel.add(label);

            // Adding JPanel to JFrame
            frame.add(panel);
            panel.add(button);
            panel.add(HistoryButton);

            frame.setVisible(true);

        });
    }
}

