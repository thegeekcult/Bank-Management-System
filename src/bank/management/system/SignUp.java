
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class SignUp extends JFrame implements ActionListener{
    
    long random;
    JTextField nametf,fnametf,emailtf,addrtf,cititf,statetf,pintf;
    JButton jb;
    JDateChooser jd;
    JRadioButton male,female,y,n;
    
    SignUp(){
        
        setLayout(null);
        
        Random ran =new Random();
        random = Math.abs((ran.nextLong() % 9000L) + 1000L);
        
        JLabel formno = new JLabel("APPLICATION FORM NO. "+ random);
        formno.setFont(new Font("Raleway", Font.BOLD, 38));
        formno.setBounds(140, 20, 600, 40);
        add(formno);
        
        JLabel personalDetails = new JLabel("Page1:Personal Details");
        personalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        personalDetails.setBounds(290, 80, 400, 30);
        add(personalDetails);
        
        JLabel name = new JLabel("Name:");
        name.setFont(new Font("Raleway", Font.BOLD, 22));
        name.setBounds(100, 140, 100, 30);
        add(name);
        
        nametf= new JTextField();
        nametf.setFont(new Font("Raleway", Font.BOLD, 14));
        nametf.setBounds(300, 140, 400, 30);
        add(nametf);
        
        JLabel fname = new JLabel("Father's Name:");
        fname.setFont(new Font("Raleway", Font.BOLD, 20));
        fname.setBounds(100, 190, 200, 30);
        add(fname);
        
         fnametf= new JTextField();
        fnametf.setFont(new Font("Raleway", Font.BOLD, 14));
        fnametf.setBounds(300, 190, 400, 30);
        add(fnametf);
        
        JLabel dob = new JLabel("Date Of Birth:");
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        dob.setBounds(100, 240, 200, 30);
        add(dob);
        jd = new JDateChooser();
        jd.setBounds(300, 240, 400, 30);
        jd.setForeground(Color.red);
        add(jd);
        
        JLabel gen = new JLabel("Gender:");
        gen.setFont(new Font("Raleway", Font.BOLD, 20));
        gen.setBounds(100, 290, 200, 30);
        add(gen);
        
         male = new JRadioButton("Male");
        male.setBounds(300, 290, 100, 30);
        male.setBackground(Color.white);
        add(male);
    
         female = new JRadioButton("Female");
        female.setBounds(450, 290, 100, 30);
        female.setBackground(Color.white);
        add(female);
        
        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);
        
        JLabel email = new JLabel("Email Address:");
        email.setFont(new Font("Raleway", Font.BOLD, 20));
        email.setBounds(100, 340, 200, 30);
        add(email);
        
         emailtf= new JTextField();
        emailtf.setFont(new Font("Raleway", Font.BOLD, 14));
        emailtf.setBounds(300, 340, 400, 30);
        add(emailtf);
        
        JLabel marid = new JLabel("Maritial Status:");
        marid.setFont(new Font("Raleway", Font.BOLD, 20));
        marid.setBounds(100, 390, 200, 30);
        add(marid);
        
         y = new JRadioButton("Yes");
        y.setBounds(300, 390, 80, 30);
        y.setBackground(Color.white);
        add(y);
    
         n = new JRadioButton("No");
        n.setBounds(450, 390, 80, 30);
        n.setBackground(Color.white);
        add(n);
        
        ButtonGroup yn = new ButtonGroup();
        yn.add(y);
        yn.add(n);
        
        
        
        JLabel addr = new JLabel("Address:");
        addr.setFont(new Font("Raleway", Font.BOLD, 20));
        addr.setBounds(100, 440, 200, 30);
        add(addr);
        
         addrtf= new JTextField();
        addrtf.setFont(new Font("Raleway", Font.BOLD, 14));
        addrtf.setBounds(300, 440, 400, 30);
        add(addrtf);
        
        JLabel citi = new JLabel("City:");
        citi.setFont(new Font("Raleway", Font.BOLD, 20));
        citi.setBounds(100, 490, 200, 30);
        add(citi);
        
        cititf= new JTextField();
        cititf.setFont(new Font("Raleway", Font.BOLD, 14));
        cititf.setBounds(300, 490, 400, 30);
        add(cititf);
        
        JLabel state = new JLabel("State:");
        state.setFont(new Font("Raleway", Font.BOLD, 20));
        state.setBounds(100, 540, 200, 30);
        add(state);
        
        statetf= new JTextField();
        statetf.setFont(new Font("Raleway", Font.BOLD, 14));
        statetf.setBounds(300, 540, 400, 30);
        add(statetf);
        
        JLabel pin = new JLabel("Pin Code:");
        pin.setFont(new Font("Raleway", Font.BOLD, 20));
        pin.setBounds(100, 590, 200, 30);
        add(pin);
        
         pintf= new JTextField();
        pintf.setFont(new Font("Raleway", Font.BOLD, 14));
        pintf.setBounds(300, 590, 400, 30);
        add(pintf);
        
        
        jb =new JButton("Next");
        jb.setBackground(Color.black);
        jb.setForeground(Color.white);
        jb.setBounds(620, 660, 80, 30);
        jb.addActionListener(this);
        add(jb);
        
        
       getContentPane().setBackground(Color.WHITE);
        
       setSize(850, 800);
       setLocation(350, 10);
       setVisible(true);
    
    
    }
    
    public void actionPerformed(ActionEvent ae){
        String formno=""+ random;
        String name = nametf.getText();
        String fname = fnametf.getText();
        String dob= ((JTextField) jd.getDateEditor().getUiComponent()).getText();
        String gender =null;
        if(male.isSelected()){
            gender="Male";
        }
        else if(female.isSelected()){
            gender="Female";
        }
        
        String email = emailtf.getText();
        String marital=null;
        if(y.isSelected()){
            marital="Yes";
        } else if(n.isSelected()){
            marital="No";
        
        }
        String address = addrtf.getText();
        String city = cititf.getText();
        String state = statetf.getText();
        String pin = pintf.getText();
        
        try{
            if(name.equals("")){
                JOptionPane.showMessageDialog(null, "Name is Required!");
            } else{
                Conn c = new Conn();
                String querry = "insert into singup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+address+"','"+city+"','"+state+"','"+pin+"')";
                c.s.executeUpdate(querry);
            
                setVisible(false);
                new SignUp2(formno).setVisible(true);
            }
        }
        
        catch (Exception e){
            System.out.println(e);
        
        }
        
        
    
    }
    
    public static void main(String[] args){
        new SignUp();
    
    }
    
}
