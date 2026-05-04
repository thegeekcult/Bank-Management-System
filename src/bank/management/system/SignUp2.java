 
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class SignUp2 extends JFrame implements ActionListener{
    
    
    JTextField adhartf,pantf;
    JButton jb;
    JRadioButton en,ey,y,n;
    JComboBox relegion,cast,inc,eq,occ;
    String formno;
    
    SignUp2(String formno){
        this.formno = formno;
        setLayout(null);
        
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2");
        
        
        
        JLabel additionalDetails = new JLabel("Page2:Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD, 22));
        additionalDetails.setBounds(290, 80, 400, 30);
        add(additionalDetails);
        
        JLabel name = new JLabel("Relegion:");
        name.setFont(new Font("Raleway", Font.BOLD, 22));
        name.setBounds(100, 140, 100, 30);
        add(name);
        
        String[] valrele = {"Hindu","Muslim","Christian","Sikh","Others"};
        relegion = new JComboBox(valrele);
        relegion.setBounds(300, 140, 400, 30);
        relegion.setBackground(Color.white);
        add(relegion);
        
        JLabel fname = new JLabel("Category:");
        fname.setFont(new Font("Raleway", Font.BOLD, 20));
        fname.setBounds(100, 190, 200, 30);
        add(fname);
        
        String[] valcast= {"General","OBC","SC","ST","Other"};
        cast = new JComboBox(valcast);
        cast.setBounds(300, 190, 400, 30);
        cast.setBackground(Color.white);
        add(cast);
        
        JLabel dob = new JLabel("Income");
        dob.setFont(new Font("Raleway", Font.BOLD, 20));
        dob.setBounds(100, 240, 200, 30);
        add(dob);
        String[] valincome= {"Null","< 1,50,000","< 2,50,000","< 5,00,000","upto 10,00,000","others"};
        inc = new JComboBox(valincome);
        inc.setBounds(300, 240, 400, 30);
        inc.setBackground(Color.white);
        add(inc);
        
        JLabel gen = new JLabel("Educational");
        gen.setFont(new Font("Raleway", Font.BOLD, 20));
        gen.setBounds(100, 290, 200, 30);
        add(gen);
        JLabel email = new JLabel("Qualification:");
        email.setFont(new Font("Raleway", Font.BOLD, 20));
        email.setBounds(100, 315, 200, 30);
        add(email);
        
        String[] eduval= {"Non-Graduatation","Graduate","Post Graduation","Doctrate","Others"};

        
        eq = new JComboBox(eduval);
        eq.setBounds(300, 315, 400, 30);
        eq.setBackground(Color.white);
        add(eq);
        
        
        JLabel marid = new JLabel("Occupation:");
        marid.setFont(new Font("Raleway", Font.BOLD, 20));
        marid.setBounds(100, 390, 200, 30);
        add(marid);
        
        String[] occupation= {"Salaried","Self-Employed","Bussiness","Student","Retired","Others"};
        occ = new JComboBox(occupation);
        occ.setBounds(300, 390, 400, 30);
        occ.setBackground(Color.white);
        add(occ);
        
        
        
        
        JLabel addr = new JLabel("PAN NUMBER:");
        addr.setFont(new Font("Raleway", Font.BOLD, 20));
        addr.setBounds(100, 440, 200, 30);
        add(addr);
        
        pantf= new JTextField();
        pantf.setFont(new Font("Raleway", Font.BOLD, 14));
        pantf.setBounds(300, 440, 400, 30);
        add(pantf);
        
        JLabel citi = new JLabel("Adhar Number:");
        citi.setFont(new Font("Raleway", Font.BOLD, 20));
        citi.setBounds(100, 490, 200, 30);
        add(citi);
        
        adhartf= new JTextField();
        adhartf.setFont(new Font("Raleway", Font.BOLD, 14));
        adhartf.setBounds(300, 490, 400, 30);
        add(adhartf);
        
        JLabel state = new JLabel("Senior Citizen:");
        state.setFont(new Font("Raleway", Font.BOLD, 20));
        state.setBounds(100, 540, 200, 30);
        add(state);
        
        y = new JRadioButton("Yes");
        y.setBounds(300, 540, 80, 30);
        y.setBackground(Color.white);
        add(y);
    
        n = new JRadioButton("No");
        n.setBounds(450, 540, 80, 30);
        n.setBackground(Color.white);
        add(n);
        
        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(y);
        seniorGroup.add(n);
        
        JLabel pin = new JLabel("Existing Account:");
        pin.setFont(new Font("Raleway", Font.BOLD, 20));
        pin.setBounds(100, 590, 200, 30);
        add(pin);
        
        ey = new JRadioButton("Yes");
        ey.setBounds(300, 590, 80, 30);
        ey.setBackground(Color.white);
        add(ey);
    
        en = new JRadioButton("No");
        en.setBounds(450, 590, 80, 30);
        en.setBackground(Color.white);
        add(en);;
        
        ButtonGroup existingAccGroup = new ButtonGroup();
        existingAccGroup.add(ey);
        existingAccGroup.add(en);
        
        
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
        
        String srelegion = (String)relegion.getSelectedItem();
        String scategory = (String) cast.getSelectedItem();
        String sincome = (String) inc.getSelectedItem();
        String seducation = (String) eq.getSelectedItem();
        String soccupation = (String) occ.getSelectedItem();
        String pan = pantf.getText();
        String adhar = adhartf.getText();
         
        String Ssenior=null;
        if(y.isSelected()){
            Ssenior="Yes";
        } else if(n.isSelected()){
            Ssenior="No";
        }
        
        String existacc =null;
        if(ey.isSelected()){
            existacc="Yes";
        } else if(en.isSelected()){
            existacc="No";
        }
        
        
        try{
            
                Conn c = new Conn();
                String querry = "insert into signup2 values('"+formno+"','"+srelegion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+pan+"','"+adhar+"','"+Ssenior+"','"+existacc+"')";
                c.s.executeUpdate(querry);
            
            setVisible(false);
            new SignUp3(formno).setVisible(true);
        }
        
        catch (Exception e){
            System.out.println(e);
        
        }
        
        
    
    }
    
    public static void main(String[] args){
        new SignUp2("");
    
    }
    
}
