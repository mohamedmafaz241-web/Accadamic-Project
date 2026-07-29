import javax.swing.*;

public class Dashboard {

    public Dashboard() {

        JFrame frame = new JFrame("AgriSphere AI - Dashboard");

        frame.setSize(750, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Title
        JLabel title = new JLabel("AGRISPHERE AI - SMART FARMING ASSISTANT");
        title.setBounds(190, 20, 400, 35);
        frame.add(title);

        // Row 1
        JButton profile = new JButton("Farmer Profile");
        profile.setBounds(80, 90, 180, 45);
        frame.add(profile);

        JButton crop = new JButton("Crop Details");
        crop.setBounds(285, 90, 180, 45);
        frame.add(crop);

        JButton expense = new JButton("Expense");
        expense.setBounds(490, 90, 180, 45);
        frame.add(expense);

        // Row 2
        JButton profit = new JButton("Profit");
        profit.setBounds(80, 165, 180, 45);
        frame.add(profit);

        JButton scheme = new JButton("Government Schemes");
        scheme.setBounds(285, 165, 180, 45);
        frame.add(scheme);

        JButton weather = new JButton("Weather");
        weather.setBounds(490, 165, 180, 45);
        frame.add(weather);

        // Row 3
        JButton advisor = new JButton("AI Crop Advisor");
        advisor.setBounds(180, 240, 180, 45);
        frame.add(advisor);

        JButton report = new JButton("Farm Report");
        report.setBounds(390, 240, 180, 45);
        frame.add(report);

        // Logout
        JButton logout = new JButton("Logout");
        logout.setBounds(285, 335, 180, 45);
        frame.add(logout);

        // Button Actions

        profile.addActionListener(e -> {
            new FarmerProfile();
        });

        crop.addActionListener(e -> {
            new CropDetails();
        });

        expense.addActionListener(e -> {
            new Expense();
        });

        profit.addActionListener(e -> {
            new Profit();
        });

        scheme.addActionListener(e -> {
            new GovernmentSchemes();
        });

        weather.addActionListener(e -> {
            new Weather();
        });

        advisor.addActionListener(e -> {
            new CropAdvisor();
        });

        report.addActionListener(e -> {
            new FarmReport();
        });

        logout.addActionListener(e -> {
            frame.dispose();
            new Login();
        });

        frame.setVisible(true);
    }
}