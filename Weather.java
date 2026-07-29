import javax.swing.*;

public class Weather {

    public Weather() {

        JFrame frame = new JFrame("Weather Information");
        frame.setSize(500,400);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("Today's Weather");
        title.setBounds(180,20,200,30);
        frame.add(title);

        JLabel temp = new JLabel("Temperature : 31°C");
        temp.setBounds(50,70,250,30);
        frame.add(temp);

        JLabel humidity = new JLabel("Humidity : 72%");
        humidity.setBounds(50,120,250,30);
        frame.add(humidity);

        JLabel rain = new JLabel("Rain Chance : 60%");
        rain.setBounds(50,170,250,30);
        frame.add(rain);

        JTextArea advice = new JTextArea();
        advice.setText(
            "AI Advice:\n\n" +
            "• Rain is expected.\n" +
            "• Avoid irrigation today.\n" +
            "• Check crop drainage.\n" +
            "• Protect fertilizers from rain."
        );

        advice.setEditable(false);

        JScrollPane scroll = new JScrollPane(advice);
        scroll.setBounds(50,220,380,100);
        frame.add(scroll);

        frame.setVisible(true);
    }
}