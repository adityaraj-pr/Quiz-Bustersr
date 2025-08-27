package quiz.application;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame implements ActionListener {

    JButton rules, back;
    JTextField tfname;
    int screenWidth, screenHeight;

    Login() {
        
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        screenWidth = screenSize.width;
        screenHeight = screenSize.height;

        // Full screen settings
        setUndecorated(true); 
        setSize(screenWidth, screenHeight);
        setLocation(0, 0);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/interface.jpg"));
        Image img = i1.getImage().getScaledInstance(screenWidth / 2, screenHeight, Image.SCALE_SMOOTH);
        JLabel image = new JLabel(new ImageIcon(img));
        image.setBounds(0, 0, screenWidth / 2, screenHeight);
        add(image);

        
        int rightPanelX = screenWidth / 2;
        int rightPanelWidth = screenWidth / 2;

        int componentWidth = 400;
        int componentHeight = 40;
        int spacing = 30;

        int totalHeight = componentHeight * 4 + spacing * 3;
        int startY = (screenHeight - totalHeight) / 2;

        int centerX = rightPanelX + (rightPanelWidth - componentWidth) / 2;

        // Heading
        JLabel heading = new JLabel("Quiz Busters", SwingConstants.CENTER);
        heading.setFont(new Font("Courier New", Font.BOLD, 48));
        heading.setForeground(Color.RED);
        heading.setBounds(centerX, startY, componentWidth, componentHeight);
        add(heading);

        // Name Label
        JLabel name = new JLabel("Enter Your Name");
        name.setFont(new Font("Mongolian Baiti", Font.BOLD, 40));
        name.setForeground(Color.BLACK);
        name.setBounds(centerX, startY + componentHeight + spacing, componentWidth, componentHeight);
        add(name);

        // Text Field
        tfname = new JTextField();
        tfname.setFont(new Font("Times New Roman", Font.BOLD, 20));
        tfname.setBounds(centerX, startY + 2 * (componentHeight + spacing), componentWidth, componentHeight);
        add(tfname);

        // Rules Button
        rules = new JButton("Rules");
        rules.setFont(new Font("Tahoma", Font.BOLD, 16));
        rules.setBounds(centerX, startY + 3 * (componentHeight + spacing), 180, 35);
        rules.setBackground(new Color(30, 144, 254));
        rules.setForeground(Color.white);
        rules.addActionListener(this);
        add(rules);

        // Back Button
        back = new JButton("Back");
        back.setFont(new Font("Tahoma", Font.BOLD, 16));
        back.setBounds(centerX + 220, startY + 3 * (componentHeight + spacing), 180, 35);
        back.setBackground(new Color(30, 144, 254));
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == rules) {
            String name = tfname.getText().trim();
            if (name.equals("")) {
                JOptionPane.showMessageDialog(this, "Please enter your name.");
            } else {
                setVisible(false);
                new Rules(name);  
            }
        } else if (ae.getSource() == back) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
