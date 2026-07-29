import javax.swing.*;

public class FarmerProfile {

    public FarmerProfile() {

        JFrame frame = new JFrame("Farmer Profile");
        frame.setSize(500, 450);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Farmer Profile");
        title.setBounds(180, 20, 150, 30);
        frame.add(title);

        JLabel nameLabel = new JLabel("Name");
        nameLabel.setBounds(50, 70, 100, 30);
        frame.add(nameLabel);

        JTextField nameText = new JTextField();
        nameText.setBounds(180, 70, 200, 30);
        frame.add(nameText);

        JLabel villageLabel = new JLabel("Village");
        villageLabel.setBounds(50, 120, 100, 30);
        frame.add(villageLabel);

        JTextField villageText = new JTextField();
        villageText.setBounds(180, 120, 200, 30);
        frame.add(villageText);

        JLabel districtLabel = new JLabel("District");
        districtLabel.setBounds(50, 170, 100, 30);
        frame.add(districtLabel);

        JTextField districtText = new JTextField();
        districtText.setBounds(180, 170, 200, 30);
        frame.add(districtText);

        JLabel phoneLabel = new JLabel("Phone");
        phoneLabel.setBounds(50, 220, 100, 30);
        frame.add(phoneLabel);

        JTextField phoneText = new JTextField();
        phoneText.setBounds(180, 220, 200, 30);
        frame.add(phoneText);

        JLabel landLabel = new JLabel("Land (Acres)");
        landLabel.setBounds(50, 270, 100, 30);
        frame.add(landLabel);

        JTextField landText = new JTextField();
        landText.setBounds(180, 270, 200, 30);
        frame.add(landText);

        JButton save = new JButton("Save");
        save.setBounds(180, 330, 100, 35);
        frame.add(save);

        save.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame,
                "Profile Saved Successfully!\n\n" +
                "Name : " + nameText.getText() +
                "\nVillage : " + villageText.getText() +
                "\nDistrict : " + districtText.getText() +
                "\nPhone : " + phoneText.getText() +
                "\nLand : " + landText.getText() + " Acres");
        });

        frame.setVisible(true);
    }
}