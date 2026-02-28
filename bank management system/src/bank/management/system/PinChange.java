
package bank;
import javax.swing.*;
import java.awt.*;//for image icon
import java.awt.event.*;//for action listner



public class PinChange extends JFrame implements ActionListener {// to perfrom the action
    JPasswordField newPin,renewPin;
    JButton change,back;
    String pinnumber;
    PinChange(String pinnumber){
        this.pinnumber=pinnumber;
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));//uploading an image from the icons
        Image i2 = i1.getImage().getScaledInstance(900, 900, Image.SCALE_DEFAULT);//scaling down the image
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);//creating the label
        image.setBounds(0, 0, 900, 900);
        add(image);
        
        JLabel text = new JLabel("CHANGE YOUR PIN");
        text.setBounds(200, 300, 700, 35);
        text.setForeground(Color.WHITE);//to set the foreground color
        text.setFont(new Font("System",Font.BOLD, 17));
        image.add(text);
        
        JLabel pintext = new JLabel("New pin:");
        pintext.setBounds(165, 340, 180, 25);
        pintext.setForeground(Color.WHITE);//to set the foreground color
        pintext.setFont(new Font("System",Font.BOLD, 17));
        image.add(pintext);
        
        newPin = new JPasswordField();
        newPin.setFont(new Font("Raleway",Font.BOLD,14));
        newPin.setBackground(Color.WHITE);
        newPin.setForeground(Color.BLACK);
        newPin.setBounds(330,340, 180, 30);
        image.add(newPin);
        //creating the re enter label
        JLabel repintext = new JLabel("Re-Enter New pin:");
        repintext.setBounds(165, 380, 180, 25);
        repintext.setForeground(Color.WHITE);//to set the foreground color
        repintext.setFont(new Font("System",Font.BOLD, 17));
        image.add(repintext);
        
        renewPin = new JPasswordField();
        renewPin.setFont(new Font("Raleway",Font.BOLD,14));
        renewPin.setBackground(Color.WHITE);
        renewPin.setForeground(Color.BLACK);
        renewPin.setBounds(330,380, 180, 25);
        image.add(renewPin);
        //creating the change button
        change = new JButton("Change");
        change.setBounds(355, 465, 150, 30);
        change.addActionListener(this);
        image.add(change);
        //ceating the back button
        back = new JButton("Back");
        back.setBounds(355, 505, 150, 30);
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
                String npin = newPin.getText();
                String rpin = newPin.getText();
                if(!npin.equals(rpin)){
                    JOptionPane.showMessageDialog(null, "Entered PIN does not match");
                    return;
                    }
                
                if(npin.equals("")){
                    JOptionPane.showMessageDialog(null, "Please Enter new pin");
                    return;
                }
                
                if(rpin.equals("")){
                    JOptionPane.showMessageDialog(null, "Please Enter re-enter new pin");
                    return;
                }
                
                Conn conn =new Conn();
                String  query1="update bank set pin = '"+rpin+"' where pin='"+pinnumber+"'";
                String  query2="update login set pin = '"+rpin+"' where pin='"+pinnumber+"'";
                String  query3="update signupthree set pinnumber = '"+rpin+"' where pinnumber='"+pinnumber+"'";
                conn.s.executeUpdate(query1);//dml command to update database
                conn.s.executeUpdate(query2);
                conn.s.executeUpdate(query3);
            
                JOptionPane.showMessageDialog(null, "pin changed succesfully");
                setVisible(false);
                new Transactions(rpin).setVisible(true);
            
                }catch(Exception e){
                System.out.println(e);
            }   
            
        }else{
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
        }

    }
    
    
    
    public static void main(String[] args){
        new PinChange("").setVisible(true);
        
        
    }
    
}
