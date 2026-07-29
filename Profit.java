import javax.swing.*;

public class Profit {

    public Profit() {

        JFrame frame = new JFrame("Profit");
        frame.setSize(500,300);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel label = new JLabel("Profit Amount");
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
                "Profit Saved: ₹" + amount.getText()
            );
        });

        frame.setVisible(true);
    }
}
