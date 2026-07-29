import javax.swing.*;

public class Expense {

    public Expense() {

        JFrame frame = new JFrame("Expense");

        frame.setSize(500,400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel label = new JLabel("Expense Amount");
        label.setBounds(50,50,120,30);
        frame.add(label);

        JTextField amount = new JTextField();
        amount.setBounds(180,50,200,30);
        frame.add(amount);

        JButton save = new JButton("Save");
        save.setBounds(180,120,100,35);
        frame.add(save);

        save.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                frame,
                "Expense Saved: ₹" + amount.getText()
            );
        });

        frame.setVisible(true);
    }
}