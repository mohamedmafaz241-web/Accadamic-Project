import javax.swing.*;

public class FarmReport {

    public FarmReport() {

        JFrame frame = new JFrame("Farm Report");
        frame.setSize(600,450);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Farm Summary Report");
        title.setBounds(220,20,200,30);
        frame.add(title);

        JTextArea report = new JTextArea();

        report.setText(
                "========== FARM REPORT ==========\n\n" +
                "Farmer Name : Demo Farmer\n" +
                "Village : Demo Village\n" +
                "District : Demo District\n\n" +

                "Crop : Paddy\n" +
                "Land : 5 Acres\n" +
                "Season : Kharif\n\n" +

                "Expense : ₹25,000\n" +
                "Profit : ₹42,000\n\n" +

                "Weather : Rain Expected\n\n" +

                "AI Advice :\n" +
                "- Monitor soil moisture.\n" +
                "- Apply fertilizer as recommended.\n" +
                "- Protect crops from heavy rain.\n\n" +

                "Farm Health Score : 88/100"
        );

        report.setEditable(false);

        JScrollPane scroll = new JScrollPane(report);
        scroll.setBounds(40,70,500,280);

        frame.add(scroll);

        frame.setVisible(true);
    }
}