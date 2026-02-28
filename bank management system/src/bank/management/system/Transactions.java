
package bank;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transactions extends JFrame implements ActionListener  {
     JButton deposit, withdrawl, ministatement, pinchange, fastcash, balanceenquiry, exit;
     String pinnumber;


    
    Transactions(String pinnumber){
        this.pinnumber=pinnumber;//to not use agin in further steps
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));//uploading an image from the icons
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);//scaling down the image
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);//creating the label
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        JLabel text = new JLabel("Please select your Transaction");
        text.setBounds(200, 300, 700, 35);
        text.setForeground(Color.WHITE);//to set the foreground color
        text.setFont(new Font("System",Font.BOLD, 17));
        image.add(text);//to add the text on to the image
        
        
        // aading the deposit button 
        deposit = new JButton("DEPOSIT");
        deposit.setBounds(170, 415, 140, 30);
        deposit.addActionListener(this);
        image.add(deposit);
        
        // adding the withdrawal button
        withdrawl = new JButton("CASH WITHDRAWAL");
        withdrawl.setBounds(355, 415, 140, 30);
        withdrawl.setFont(new Font("System",Font.BOLD, 10));
        withdrawl.addActionListener(this);
        image.add(withdrawl);
        
        fastcash = new JButton("FAST CASH");
        fastcash.setBounds(170, 450, 140, 30);
        fastcash.addActionListener(this);
        image.add(fastcash);
        // adding the ministatement button
        ministatement = new JButton("MINI STATEMENT");
        ministatement.setFont(new Font("System",Font.BOLD, 12));
        ministatement.setBounds(355, 450, 140, 30);
        ministatement.addActionListener(this);
        image.add(ministatement);
        
        //adding the pinchange button
        pinchange = new JButton("PIN CHANGE");
        pinchange.setBounds(170, 485, 140, 30);
        pinchange.addActionListener(this);
        image.add(pinchange);
        
        //creating the button of the balance enquiry
        balanceenquiry = new JButton("BALANCE ENQUIRY");
        balanceenquiry.setBounds(355, 485, 140, 30);
        balanceenquiry.setFont(new Font("System",Font.BOLD, 11));
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);
        
        //creating the exit button
        exit = new JButton("EXIT");
        exit.setBounds(355, 520, 140, 30);
        exit.addActionListener(this);
        image.add(exit);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);

        
    }
    public void actionPerformed(ActionEvent ae){
         if (ae.getSource() == exit) {
            System.exit(0);
        }else if(ae.getSource()== deposit){
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
        }else if(ae.getSource()== withdrawl){
            setVisible(false);
            new Withdrawl(pinnumber).setVisible(true);
            
        }else if(ae.getSource()== fastcash){
            setVisible(false);
            new FastCash(pinnumber).setVisible(true);
            
        }else if(ae.getSource()== pinchange){
            setVisible(false);
            new PinChange(pinnumber).setVisible(true);
   
        }else if(ae.getSource()== balanceenquiry){
            setVisible(false);
            new BalanceEnquiry(pinnumber).setVisible(true);
            
        }else if(ae.getSource()== ministatement){
            new MiniStatement(pinnumber).setVisible(true);
        }
    }


    
    
    public static void main(String[] args){
       new Transactions(""); 
    }
}
