package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Rules extends JFrame implements ActionListener {

    String name;
    JButton start, back;

    Rules(String name) {
        this.name = name;

        // Fullscreen setup
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        setUndecorated(true);
        setSize(screenWidth, screenHeight);
        setLocation(0, 0);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

       
        int contentWidth = 900;
        int xCenter = (screenWidth - contentWidth) / 2;
        int currentY = 100;

        // Heading
        JLabel heading = new JLabel("Welcome " + name + " To Quiz Busters", SwingConstants.CENTER);
        heading.setFont(new Font("Courier New", Font.BOLD, 36));
        heading.setForeground(new Color(255, 0, 0));
        heading.setBounds(xCenter, currentY, contentWidth, 50);
        add(heading);

        // Rules label
        currentY += 80;
        JLabel rules = new JLabel();
        rules.setFont(new Font("Tahoma", Font.PLAIN, 18));
        rules.setBounds(xCenter, currentY, contentWidth, 400);
        rules.setText(
                "<html>" +
                        "1. Each question must be answered within a specified time limit (in 15 seconds).<br><br>" +
                        "2. Once a question is answered or skipped, users cannot go back to change their response.<br><br>" +
                        "3. Each user is allowed to attempt the quiz only once.<br><br>" +
                        "4. Crying is allowed but please do so quietly.<br><br>" +
                        "5. If the time runs out, the quiz is automatically submitted, and the score is calculated based on attempted questions.<br><br>" +
                        "6. Users are not allowed to use external help (books, internet, other people) during the quiz.<br><br>" +
                        "7. Each correct answer awards points (Correct Answers +10, Incorrect or Unanswered +0).<br><br>" +
                        "8. Results are displayed immediately or after a fixed time.<br><br>" +
                        "-------------------- BEST OF LUCK --------------------"+
                        "</html>"
        );
        add(rules);

        // Buttons
        int buttonWidth = 150;
        int buttonHeight = 40;
        int buttonY = screenHeight - 100;

        back = new JButton("Back");
        back.setBounds(xCenter + 150, buttonY, buttonWidth, buttonHeight);
        styleButton(back);
        add(back);

        start = new JButton("Start");
        start.setBounds(xCenter + 350, buttonY, buttonWidth, buttonHeight);
        styleButton(start);
        add(start);

        setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setFont(new Font("Tahoma", Font.BOLD, 16));
        btn.setBackground(new Color(30, 144, 254));
        btn.setForeground(Color.WHITE);
        btn.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == start) {
            setVisible(false);
            new Quiz(name);
        } else {
            setVisible(false);
            new Login();
        }
    }

    public static void main(String[] args) {
        new Rules("User");
    }
}
