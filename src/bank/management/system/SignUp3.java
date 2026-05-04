
package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;



public class SignUp3 extends JFrame implements ActionListener {
    
    JRadioButton r1, r2, r3, r4;
    JCheckBox c1, c2, c3, c4, c5, c6, c7;
    JButton submit, cancel;
    JLabel l1, l2, card, number, cardn, pin, pnumber, pinn, services;
    String formno;
    SignUp3(String formno){
        this.formno=formno;
   setLayout(null);

   l1 = new JLabel("Page 3: Account Details");
   l1.setFont(new Font("Raleway", Font.BOLD, 22));
   l1.setBounds(280, 40, 400, 40);
   add(l1);
   
   l2 = new JLabel("Account Type");
   l2.setFont(new Font("Raleway", Font.BOLD, 22));
   l2.setBounds(100, 140, 200, 30);
   add(l2);
   
   r1 = new JRadioButton("Saving Account");
   r1.setFont(new Font("Raleway", Font.BOLD, 16));
   r1.setBackground(Color.white);
   r1.setBounds(100, 180, 250, 20);
   add(r1);
   
   r2 = new JRadioButton("Fixed Deposit Account");
   r2.setFont(new Font("Raleway", Font.BOLD, 16));
   r2.setBackground(Color.white);
   r2.setBounds(350, 180, 250, 20);
   add(r2);
   
   r3 = new JRadioButton("Current Account");
   r3.setFont(new Font("Raleway", Font.BOLD, 16));
   r3.setBackground(Color.white);
   r3.setBounds(100, 220, 250, 20);
   add(r3);
   
   r4 = new JRadioButton("Recurring Deposit Account");
   r4.setFont(new Font("Raleway", Font.BOLD, 16));
   r4.setBackground(Color.white);
   r4.setBounds(350, 220, 250, 20);
   add(r4);
   
   ButtonGroup ga =new ButtonGroup();
   ga.add(r1);
   ga.add(r2);
   ga.add(r3);
   ga.add(r4);
   
   card = new JLabel("Card Number:9");
   card.setFont(new Font("Raleway", Font.BOLD, 22));
   card.setBounds(100, 300, 200, 30);
   add(card);
   
   number = new JLabel("XXXX-XXXX-XXXX-4106");
   number.setFont(new Font("Raleway", Font.BOLD, 22));
   number.setBounds(330, 300, 290, 30);
   add(number);
   
   cardn = new JLabel("This is your 16 digit Card Number");
   cardn.setFont(new Font("Raleway", Font.BOLD, 12));
   cardn.setBounds(100, 330, 290, 20);
   add(cardn);
   
   pin = new JLabel("PIN:");
   pin.setFont(new Font("Raleway", Font.BOLD, 22));
   pin.setBounds(100, 370, 200, 30);
   add(pin);
   
   pnumber = new JLabel("XXXX");
   pnumber.setFont(new Font("Raleway", Font.BOLD, 22));
   pnumber.setBounds(330, 370, 150, 30);
   add(pnumber);
   
   pinn = new JLabel("This is your 4 digit Password");
   pinn.setFont(new Font("Raleway", Font.BOLD, 12));
   pinn.setBounds(100, 400, 290, 20);
   add(pinn);
   
   services = new JLabel("Services Required");
   services.setFont(new Font("Raleway", Font.BOLD, 22));
   services.setBounds(100, 450, 400, 30);
   add(services);
   
   c1 = new JCheckBox("ATM Card");
   c1.setBackground(Color.white);
   c1.setFont(new Font("Raleway", Font.BOLD, 16));
   c1.setBounds(100, 500, 200, 30);
   add(c1);
   
   c2 = new JCheckBox("Internet Banking");
   c2.setBackground(Color.white);
   c2.setFont(new Font("Raleway", Font.BOLD, 16));
   c2.setBounds(350, 500, 200, 30);
   add(c2);
   
   c3 = new JCheckBox("Mobile Banking");
   c3.setBackground(Color.white);
   c3.setFont(new Font("Raleway", Font.BOLD, 16));
   c3.setBounds(100, 550, 200, 30);
   add(c3);
   
   c4 = new JCheckBox("EMAIL & SMS Alerts");
   c4.setBackground(Color.white);
   c4.setFont(new Font("Raleway", Font.BOLD, 16));
   c4.setBounds(350, 550, 200, 30);
   add(c4);
   
   c5 = new JCheckBox("Cheque Book");
   c5.setBackground(Color.white);
   c5.setFont(new Font("Raleway", Font.BOLD, 16));
   c5.setBounds(100, 600, 200, 30);
   add(c5);
   
   c6 = new JCheckBox("E Statement");
   c6.setBackground(Color.white);
   c6.setFont(new Font("Raleway", Font.BOLD, 16));
   c6.setBounds(350, 600, 200, 30);
   add(c6);
   
   c7 = new JCheckBox("I Hereby declare that the above entered details are correct to the best of my knowledge.");
   c7.setBackground(Color.white);
   c7.setFont(new Font("Raleway", Font.BOLD, 12));
   c7.setBounds(100, 680, 600, 30);
   add(c7);
   
   submit = new JButton("Submit");
   submit.setBackground(Color.black);
   submit.setForeground(Color.white);
   submit.setFont(new Font("Raleway", Font.BOLD, 14));
   submit.setBounds(250, 720, 100, 30);
   submit.addActionListener(this);
   add(submit);
   
   cancel = new JButton("Cancel");
   cancel.setBackground(Color.black);
   cancel.setForeground(Color.white);
   cancel.setFont(new Font("Raleway", Font.BOLD, 14));
   cancel.setBounds(420, 720, 100, 30);
   cancel.addActionListener(this);
   add(cancel);
   
   getContentPane().setBackground(Color.white);
   
   setSize(850, 820);
   setLocation(350, 0);
   setVisible(true);
   
   

}
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == submit){
            String accounttype = null;
            if(r1.isSelected()){
                accounttype = "Saving Account";
            
            }else if(r2.isSelected()){
                accounttype = "Fixed Deposit Account";
            
            }else if(r3.isSelected()){
                accounttype = "Current Account";
            
            }else if(r4.isSelected()){
                accounttype = "Recurring Deposit Account";
            
            }
        Random ran = new Random();
        String cardn = "" +Math.abs((ran.nextLong() % 90000000L) + 5040936000000000L);
        String pinn = "" +Math.abs((ran.nextLong() % 9000L) + 1000L);
        
        String facility="";
        if(c1.isSelected())
            facility= facility+"ATM CARD";
        if(c2.isSelected())
            facility= facility+"Internet Banking";
        if(c3.isSelected())
            facility= facility+"Mobile Banking";
        if(c4.isSelected())
            facility= facility+"EMAIL & SMS Alerts";
        if(c5.isSelected())
            facility= facility+"Cheque Book";
        if(c6.isSelected())
            facility= facility+"E Statement";
        try{
            if(l2.equals(""))
                JOptionPane.showMessageDialog(null, "Account type is required.");
            else{
                Conn conn = new Conn();
            String querry1="insert into signup3 values('"+formno+"', '"+accounttype+"','"+cardn+"','"+pinn+"','"+facility+"')";
            String querry2="insert into login values('"+formno+"','"+cardn+"','"+pinn+"')";
            conn.s.executeUpdate(querry1);
            conn.s.executeUpdate(querry2);
            
            JOptionPane.showMessageDialog(null,"Card Number:"+cardn+"\n Password:"+pinn);
            setVisible(false);
            new Deposit(pinn).setVisible(true);
           }         
        
        }
        catch(Exception e){
            System.out.println(e);
        }
        
        
        } else if(ae.getSource() == cancel){
           setVisible(false);
           new Login().setVisible(true);
        }
    }
    public static void main(String[] args){
   new SignUp3("");
   
    }
}
