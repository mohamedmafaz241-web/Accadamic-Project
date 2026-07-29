import javax.swing.*;

public class Login {

    public static void main(String[] args) {

        JFrame frame = new JFrame("AgriSphere AI - Login");

        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(50, 50, 100, 30);
        frame.add(userLabel);

        JTextField userText = new JTextField();
        userText.setBounds(150, 50, 150, 30);
        frame.add(userText);

        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(50, 100, 100, 30);
        frame.add(passLabel);

        JPasswordField passText = new JPasswordField();
        passText.setBounds(150, 100, 150, 30);
        frame.add(passText);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(150, 160, 100, 35);
        frame.add(loginButton);
        loginButton.addActionListener(e -> {

    String username = userText.getText();
    String password = new String(passText.getPassword());

    if(username.equals("admin") && password.equals("1234")) {
        JOptionPane.showMessageDialog(frame, "Login Successful");
    frame.dispose();
    new Dashboard();
    } else {
        JOptionPane.showMessageDialog(frame, "Invalid Username or Password");
    }

});
        frame.setVisible(true);
    }
}