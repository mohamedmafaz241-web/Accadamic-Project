import javax.swing.*;
import java.awt.event.*;

public class CropAdvisor {

    public CropAdvisor() {

        JFrame frame = new JFrame("AI Crop Advisor");
        frame.setSize(500,450);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel title = new JLabel("AI Crop Advisor");
        title.setBounds(180,20,200,30);
        frame.add(title);

        JLabel label = new JLabel("Select Problem");
        label.setBounds(50,70,120,30);
        frame.add(label);

        String[] problems = {
            "Yellow Leaves",
            "Pest Attack",
            "Low Growth",
            "Water Problem"
        };

        JComboBox<String> combo = new JComboBox<>(problems);
        combo.setBounds(180,70,200,30);
        frame.add(combo);

        JTextArea result = new JTextArea();
        result.setEditable(false);

        JScrollPane scroll = new JScrollPane(result);
        scroll.setBounds(50,130,380,180);
        frame.add(scroll);

        JButton check = new JButton("Get AI Advice");
        check.setBounds(150,340,180,35);
        frame.add(check);

        check.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                String problem = combo.getSelectedItem().toString();

                if(problem.equals("Yellow Leaves")) {

                    result.setText(
                        "Possible Cause:\nNitrogen Deficiency\n\n" +
                        "Recommendation:\n" +
                        "- Apply Nitrogen Fertilizer\n" +
                        "- Check Soil Moisture\n" +
                        "- Monitor Plant Growth"
                    );

                }
                else if(problem.equals("Pest Attack")) {

                    result.setText(
                        "Possible Cause:\nPest Infection\n\n" +
                        "Recommendation:\n" +
                        "- Use Recommended Pesticide\n" +
                        "- Remove Damaged Leaves\n" +
                        "- Consult Agriculture Officer"
                    );

                }
                else if(problem.equals("Low Growth")) {

                    result.setText(
                        "Possible Cause:\nPoor Soil Nutrition\n\n" +
                        "Recommendation:\n" +
                        "- Add Organic Manure\n" +
                        "- Soil Testing\n" +
                        "- Proper Irrigation"
                    );

                }
                else {

                    result.setText(
                        "Possible Cause:\nWater Management Issue\n\n" +
                        "Recommendation:\n" +
                        "- Improve Drainage\n" +
                        "- Avoid Over Irrigation\n" +
                        "- Water at Correct Time"
                    );

                }

            }

        });

        frame.setVisible(true);

    }

}