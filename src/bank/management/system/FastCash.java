package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class FastCash extends JFrame implements ActionListener
{
    JButton deposit, cashwitdraw, fastcash, ministatement, pinchange, balanceenquiery, exit;
    String pinno;
    FastCash(String pinno)
    {
        this.pinno = pinno;
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("./icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        JLabel text = new JLabel("Select withdraw amount:");
        text.setBounds(215, 300, 700, 35);
        text.setForeground(Color.white);
        text.setFont(new Font("System", Font.BOLD, 16));
        image.add(text);
        
        deposit = new JButton("Rs 100");
        deposit.setBounds(170, 415, 150, 30);
        deposit.addActionListener(this);
        image.add(deposit);
        
        cashwitdraw = new JButton("Rs 300");
        cashwitdraw.setBounds(355, 415, 150, 30);
        cashwitdraw.addActionListener(this);
        image.add(cashwitdraw);
        
        fastcash = new JButton("Rs 500");
        fastcash.setBounds(170, 450, 150, 30);
        fastcash.addActionListener(this);
        image.add(fastcash);
        
        ministatement = new JButton("Rs 1000");
        ministatement.setBounds(355, 450, 150, 30);
        ministatement.addActionListener(this);
        image.add(ministatement);
        
        pinchange = new JButton("Rs 2000");
        pinchange.setBounds(170, 485, 150, 30);
        pinchange.addActionListener(this);
        image.add(pinchange);
        
        balanceenquiery = new JButton("Rs 5000");
        balanceenquiery.setBounds(355, 485, 150, 30);
        balanceenquiery.addActionListener(this);
        image.add(balanceenquiery);
        
        exit = new JButton("Back");
        exit.setBounds(355, 520, 150, 30);
        exit.addActionListener(this);
        image.add(exit);
        
        
        
        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource() == exit){
            setVisible(false);
            new Transaction(pinno).setVisible(true);
        
        }else{
            String amt = ((JButton)ae.getSource()).getText().substring(3);
            Conn c = new Conn();
            try{
                ResultSet rs = c.s.executeQuery("Select * from bank where pin='"+pinno+"'");
                int balance = 0;
                while(rs.next()){
                    if(rs.getString("type").equals("Deposit")){
                        balance += Integer.parseInt(rs.getString("amount"));
                    }else{
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                }
                if(ae.getSource() != exit && balance < Integer.parseInt(amt)){
                    JOptionPane.showMessageDialog(null, "insufficient Balance");
                    return;
                }
                java.util.Date date = new java.util.Date();
                String query = "insert into bank values('"+pinno+"','"+date+"','Withdraw','"+amt+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Rs "+amt+ "Debited sucessfully");
                
                setVisible(false);
                new Transaction(pinno).setVisible(true);
            }catch(Exception e){
                System.out.println(e);
            }
            
        }
    
    }
    public static void main(String[] args){
        new FastCash("");
    }
}
