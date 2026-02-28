
package bank;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

 

public class FastCash extends JFrame implements ActionListener  {
     JButton hundred, fiveHundred, thousand, twoThousand, fiveThousand, tenThousand, back;
     String pinnumber;


    
    FastCash(String pinnumber){
        this.pinnumber=pinnumber;//to not use agin in further steps
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));//uploading an image from the icons
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);//scaling down the image
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);//creating the label
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        JLabel text = new JLabel("select withdrawal amount");
        text.setBounds(200, 300, 700, 35);
        text.setForeground(Color.WHITE);//to set the foreground color
        text.setFont(new Font("System",Font.BOLD, 17));
        image.add(text);//to add the text on to the image
        
        
        // aading the deposit button 
        hundred = new JButton("Rs 100");
        hundred.setBounds(170, 415, 150, 30);
        hundred.addActionListener(this);
        image.add(hundred);
        
        // adding the withdrawal button
        fiveHundred = new JButton("Rs 500");
        fiveHundred.setBounds(355, 415, 150, 30);
        fiveHundred.addActionListener(this);
        image.add(fiveHundred);
        
        thousand = new JButton("Rs 1000");
        thousand.setBounds(170, 450, 150, 30);
        thousand.addActionListener(this);
        image.add(thousand);

        // adding the ministatement button
        twoThousand = new JButton("Rs 2000");
        twoThousand.setBounds(355, 450, 150, 30);
        twoThousand.addActionListener(this);
        image.add(twoThousand);
        
        //adding the pinchange button
        fiveThousand = new JButton("Rs 5000");
        fiveThousand.setBounds(170, 485, 150, 30);
        fiveThousand.addActionListener(this);
        image.add(fiveThousand);
        
        //creating the button of the balance enquiry
        tenThousand = new JButton("Rs 10000");
        tenThousand.setBounds(355, 485, 150, 30);
        tenThousand.addActionListener(this);
        image.add(tenThousand);
        
        back = new JButton("BACK");
        back.setBounds(355, 520, 150, 30);
        back.addActionListener(this);
        image.add(back);

        setSize(900, 900);
        setLocation(300, 0);
        setUndecorated(true);
        setVisible(true);

        
    }
    public void actionPerformed(ActionEvent ae){
         if (ae.getSource() == back) {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }else{
             String amount=((JButton)ae.getSource()).getText().substring(3);
             Conn c = new Conn();
             try{
                 ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
                 int balance = 0;
                  while(rs.next()){//for loping every loop
                      if (rs.getString("type").equals("Deposit")){
                          balance += Integer.parseInt(rs.getString("amount"));

                      }else{
                           balance -= Integer.parseInt(rs.getString("amount"));

                      }
                      
                  }
                  if (ae.getSource() != back && balance < Integer.parseInt(amount)){
                      JOptionPane.showMessageDialog(null, "Insufficient Balance");
                      return;
                  }
                  Date date = new Date();
                  String query = "insert into bank values('"+pinnumber+"', '"+date+"', 'Withdrawl','"+amount+"')";
                  c.s.executeUpdate(query);
                  JOptionPane.showMessageDialog(null, "Rs "+ amount + "Debited Sucessfully");
                  setVisible(false);
                  new Transactions(pinnumber).setVisible(true);
             }catch (Exception e){
                  System.out.println(e);
             }
                    
        }
    }
    public static void main(String[] args){
       new FastCash(""); 
    }
}
