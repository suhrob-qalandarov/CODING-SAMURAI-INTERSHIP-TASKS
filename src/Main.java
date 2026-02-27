import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Input misoli");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(null); // Layoutni qo'lda boshqaramiz

        // Text input
        JTextField textField = new JTextField();
        textField.setBounds(50, 30, 200, 30);
        frame.add(textField);

        // Button
        JButton button = new JButton("Kiritilgan matnni ko‘rsat");
        button.setBounds(50, 70, 200, 30);
        frame.add(button);

        // Label
        JLabel label = new JLabel("Natija: ");
        label.setBounds(50, 110, 200, 30);
        frame.add(label);

        // Button bosilganda ishlaydigan event
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = textField.getText(); // inputdagi matnni olish
                label.setText("Natija: " + text);
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}