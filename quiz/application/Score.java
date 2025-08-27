package quiz.application;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Score extends JFrame implements ActionListener {

    Score(String name, int score) {

        Database.saveScore(name, score); 

        // Full screen setup
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setUndecorated(true);
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        int width = screenSize.width;
        int height = screenSize.height;

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/score.jpeg"));
        Image i2 = i1.getImage().getScaledInstance(300, 250, Image.SCALE_SMOOTH);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);

        int imageX = (width / 2) - 350;
        int imageY = (height / 2) - 100;
        image.setBounds(imageX, imageY, 300, 250);
        add(image);

        JLabel heading = new JLabel("Thank You " + name + " for Playing in Quiz Busters");
        heading.setFont(new Font("Tahoma", Font.PLAIN, 28));
        heading.setBounds((width - 700) / 2, 100, 700, 40);
        add(heading);

        JLabel lblscore = new JLabel("Your Score is " + score +" /100");
        lblscore.setFont(new Font("Tahoma", Font.PLAIN, 26));
        lblscore.setBounds((width - 300) / 2 + 150, imageY + 30, 300, 30);
        add(lblscore);

        JButton submit = new JButton("Play Again!!");
        submit.setBounds((width - 150) / 2 + 150, imageY + 100, 150, 35);
        submit.setBackground(new Color(30, 144, 255));
        submit.setForeground(Color.white);
        submit.setFont(new Font("Tahoma", Font.PLAIN, 18));
        submit.addActionListener(this);
        add(submit);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new Login();
    }

    public static void main(String arr[]) {
        new Score("User", 0);
    }
}