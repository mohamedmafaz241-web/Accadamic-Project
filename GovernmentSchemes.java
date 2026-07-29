import javax.swing.*;

public class GovernmentSchemes {

    public GovernmentSchemes() {

        JFrame frame = new JFrame("Government Schemes");
        frame.setSize(600, 400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Government Schemes for Farmers");
        title.setBounds(180, 20, 250, 30);
        frame.add(title);

        JTextArea area = new JTextArea();

        area.setText(
            "1. PM-KISAN\n\n" +
            "Financial support for eligible farmers.\n\n" +

            "2. Pradhan Mantri Fasal Bima Yojana\n\n" +
            "Crop insurance for farmers.\n\n" +

            "3. Kisan Credit Card\n\n" +
            "Low-interest agricultural loans.\n\n" +

            "4. Soil Health Card Scheme\n\n" +
            "Soil testing and fertilizer recommendations."
        );

        area.setEditable(false);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(40, 70, 500, 230);

        frame.add(scroll);

        frame.setVisible(true);
    }
}