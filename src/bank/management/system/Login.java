
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Login extends JFrame implements ActionListener {
    JButton Login, signup, clear;
    JTextField ctextf;
    JPasswordField ptextf;
    
    Login(){
        
        setTitle("Automated Bank Machine");
        
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));
        Image i2 = i1.getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        
        JLabel label = new JLabel(i3);
        label.setBounds(70, 10, 100, 100);
        add(label);
        
        JLabel text = new JLabel("Welcome To ATM");
        text.setFont(new Font("Osward", Font.BOLD, 38));
        text.setBounds(210, 40, 400, 40);
        add(text);
        
        JLabel cardno = new JLabel("Card No:");
        cardno.setFont(new Font("Raleway", Font.BOLD, 28));
        cardno.setBounds(120, 150, 150, 30);
        add(cardno);
        
        
        ctextf = new JTextField();
        ctextf.setBounds(300, 150, 230, 30);
        ctextf.setFont(new Font("Arial", Font.BOLD, 14));
        add(ctextf);
        
        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("Raleway", Font.BOLD, 28));
        pin.setBounds(120, 220, 250, 30);
        add(pin);
        
        ptextf = new JPasswordField();
        ptextf.setBounds(300, 220, 230, 30);
        ptextf.setFont(new Font("Arial", Font.BOLD, 14));
        add(ptextf);
        
        Login = new JButton("SIGN IN");
        Login.setBounds(300, 300, 100, 30);
        Login.setBackground(Color.black);
        Login.setForeground(Color.white);
        Login.addActionListener(this);
        add(Login);
        
        signup = new JButton("SIGN UP");
        signup.setBounds(300, 350, 230, 30);
        signup.setBackground(Color.black);
        signup.setForeground(Color.white);
        signup.addActionListener(this);
        add(signup);
        
        clear = new JButton("CLEAR");
        clear.setBounds(430, 300, 100, 30);
        clear.setBackground(Color.black);
        clear.setForeground(Color.white);
        clear.addActionListener(this);
        add(clear);
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(800, 480);
        setVisible(true);
        setLocation(350, 200);
        
    
    }
    public void actionPerformed(ActionEvent ae){
        if (ae.getSource() == clear){
            ctextf.setText("");
            ptextf.setText("");
            
    }else if (ae.getSource() == Login) {
    String cardno = ctextf.getText().trim();
    String pinno = ptextf.getText().trim();

    if (cardno.isEmpty() || pinno.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Please enter both Card Number and PIN");
        return;
    }

    try {
        Conn conn = new Conn(); // uses conn.c (Connection) from your Conn class

        String query = "SELECT * FROM login WHERE cardno = ? AND pinno = ?";
        PreparedStatement ps = conn.c.prepareStatement(query);
        ps.setString(1, cardno);
        ps.setString(2, pinno);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            setVisible(false);
            new Transaction(pinno).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(null, "Incorrect Card no or Pin");
        }
    } catch (Exception e) {
        System.out.println("Login Error: " + e);
    }
}
else if (ae.getSource() == signup){
        setVisible(false);
        new SignUp().setVisible(true);
    } 
        
    
    }
    public static void main(String[] args){
        new Login();
        
    
    
    }
    
}
