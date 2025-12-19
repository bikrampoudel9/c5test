import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import java.awt.Color;
import java.awt.Font;

public class RegisterGUI {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Registration Form");
        frame.setSize(500,600);
        //frame.setLocation(500,100);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setResizable(false);

        JLabel registerUserLbl = new JLabel("Register User");
        //registerUserLbl.setText("Register User");
        registerUserLbl.setSize(250,50);
        registerUserLbl.setLocation(200,40);
        Font titelFont = new Font("Arial",Font.BOLD,30);
        registerUserLbl.setFont(titelFont);
        //registerUserLbl.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        frame.add(registerUserLbl);


        JLabel firstNameLbl = new JLabel("First Name");
        firstNameLbl.setBounds(10,110,80,15);
        frame.add(firstNameLbl);

        JTextField firstNameTf = new JTextField();
        firstNameTf.setBounds(110,110,100,20);
        frame.add(firstNameTf);



        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(200,390,200,50);
        frame.add(registerBtn);




        frame.setVisible(true);


    }
}
