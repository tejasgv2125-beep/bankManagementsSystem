
package bank;
import javax.swing.*;
import java.awt.*;//for image icon
import java.awt.event.*;//for action listner
import java.sql.*;

public class BalanceEnquiry extends JFrame implements ActionListener {
    JButton back;
    String pinnumber;
    
    BalanceEnquiry(String pinnumber){
        this.pinnumber = pinnumber;
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));//uploading an image from the icons
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);//scaling down the image
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);//creating the label
        image.setBounds(0, 0, 900, 900);
        add(image); 
        //creating the JButton
        back = new JButton("Back");
        back.setBounds(355, 505, 150, 30);
        back.addActionListener(this);
        image.add(back);
        
        
        Conn c = new Conn();
        int balance = 0;
        try{
            ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
            while(rs.next()){
                if (rs.getString("type").equals("Deposit")){
                    balance += Integer.parseInt(rs.getString("amount"));
                }else{
                    balance -= Integer.parseInt(rs.getString("amount"));
                }
                
            }
        }catch(Exception e){
            System.out.println(e);
        }
        
        JLabel text = new JLabel("Your Current Account Balance is Rs"+balance);
        text.setBounds(170, 300, 400, 30);
        text.setForeground(Color.WHITE);//to set the foreground color
        text.setFont(new Font("System",Font.BOLD, 17));
        image.add(text);
        
            

        
        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);
        
    }
    
    
     public void actionPerformed(ActionEvent ae){
         setVisible(false);
         new Transactions(pinnumber).setVisible(true);
     }
    
    
    
    
    public static void main(String[] args){
        new BalanceEnquiry("").setVisible(true);
    }
}
