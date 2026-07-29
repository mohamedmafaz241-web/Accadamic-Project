import javax.swing.*;

public class CropDetails {

    public CropDetails() {

        JFrame frame = new JFrame("Crop Details");

        frame.setSize(500,400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel crop = new JLabel("Crop Name");
        crop.setBounds(50,50,100,30);
        frame.add(crop);

        JTextField cropText = new JTextField();
        cropText.setBounds(170,50,200,30);
        frame.add(cropText);

        JLabel land = new JLabel("Land (Acres)");
        land.setBounds(50,100,100,30);
        frame.add(land);

        JTextField landText = new JTextField();
        landText.setBounds(170,100,200,30);
        frame.add(landText);

        JLabel season = new JLabel("Season");
        season.setBounds(50,150,100,30);
        frame.add(season);

        JTextField seasonText = new JTextField();
        seasonText.setBounds(170,150,200,30);
        frame.add(seasonText);

        JButton save = new JButton("Save");
        save.setBounds(170,220,100,35);
        frame.add(save);

        save.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Crop Details Saved Successfully!");
        });

        frame.setVisible(true);
    }
}