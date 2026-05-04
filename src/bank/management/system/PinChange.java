package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class PinChange extends JFrame implements ActionListener
{
    JPasswordField pin, repin;
    JButton change, back;
    String pinno;
    PinChange(String pinno){
        this.pinno = pinno;
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0, 900, 900);
        add(image);
        
        JLabel text = new JLabel("CHANGE YOUR PIN");
        text.setForeground(Color.white);
        text.setFont(new Font("System", Font.BOLD, 16 ));
        text.setBounds(250, 280, 500, 35);
        image.add(text);
        
        JLabel Epin = new JLabel("New PIN:");
        Epin.setForeground(Color.white);
        Epin.setFont(new Font("System", Font.BOLD, 16 ));
        Epin.setBounds(165, 320, 180, 25);
        image.add(Epin);
        
        JLabel REpin = new JLabel("Re-Enter New PIN:");
        REpin.setForeground(Color.white);
        REpin.setFont(new Font("System", Font.BOLD, 16 ));
        REpin.setBounds(165, 360, 180, 25);
        image.add(REpin);
        
        pin = new JPasswordField();
        pin.setFont(new Font("Raleway", Font.BOLD, 25));
        pin.setBounds(330, 320, 180, 25);
        image.add(pin);
        
        repin = new JPasswordField();
        repin.setFont(new Font("Raleway", Font.BOLD, 25));
        repin.setBounds(330, 360, 180, 25);
        image.add(repin);
                
        change = new JButton("CHANGE");
        change.setBounds(355, 485, 150,30);
        change.addActionListener(this);
        image.add(change);
        
        back = new JButton("BACK");
        back.setBounds(355, 520, 150,30);
        back.addActionListener(this);
        image.add(back);
                
        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae){
      if(ae.getSource()== change){  
        try{
            String npin = pin.getText();
            String rpin = repin.getText();
            
            if(!npin.equals(rpin)){
                JOptionPane.showMessageDialog(null, "Enter correct pin again!");
                return;
            }
            if(npin.equals("")){
                JOptionPane.showMessageDialog(null, "please enter new pin!");
                return;
            }
            if(rpin.equals("")){
                JOptionPane.showMessageDialog(null, "please Re-enter new pin!");
                return;
            }
            Conn c = new Conn();
            String q1 = "update bank set pin = '"+rpin+"' where pin = '"+pinno+"'";
            String q2 = "update login set pinno = '"+rpin+"' where pinno = '"+pinno+"'";
            String q3 = "update signup3 set pinno = '"+rpin+"' where pinno = '"+pinno+"'";
            
            c.s.executeUpdate(q1);
            c.s.executeUpdate(q2);
            c.s.executeUpdate(q3);
            
            JOptionPane.showMessageDialog(null, "PIN Changed Sucessfully!");
            
          setVisible(false);
          new Transaction(rpin).setVisible(true);
            
        }catch (Exception e){
           System.out.println(e);
        }
    } else{
          setVisible(false);
          new Transaction(pinno).setVisible(true);
      }
    }
    
    public static void main(String[] args ){
        new PinChange("").setVisible(true);
    }
}
