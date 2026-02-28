
package bank;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
public class Login extends JFrame implements ActionListener{
    
    JButton login,signup,clear;//declaring the buttons globally
    JTextField cardTextField;//declaring globalluy to use in the action performer
    JPasswordField pinTextField;//using because to keep it private
    Login(){
        setTitle("ATM Machine");
        setLayout(null);
        ImageIcon i1= new ImageIcon(ClassLoader.getSystemResource("icons/logo.jpg"));//importing the image from the saved icons
        Image i2=i1.getImage().getScaledInstance(120, 110, Image.SCALE_DEFAULT);//scaling of the icon
        ImageIcon i3=new ImageIcon(i2);
        JLabel label = new JLabel(i3);
        label.setBounds(40,10,100,100);//seting the boundries of the label
        add(label);
       
        //for creating the wlecome text
        JLabel text =new JLabel("Welcome to SCE BANK ATM");
        //text.setForeground(Color.WHITE);
        text.setFont(new Font("Osward",Font.BOLD,45));
        text.setBounds(150, 40, 700, 40);
        add(text);
        
        //creating the card no
        JLabel cardno =new JLabel("CARD NO:");
        cardno.setFont(new Font("Raleway",Font.BOLD,30));
        //cardno.setForeground(Color.WHITE);
        cardno.setBounds(155, 150, 200, 40);
        add(cardno);
        
        //creating a text box for card no
        cardTextField =new JTextField();
        cardTextField.setBounds(320, 155, 250, 30);
        cardTextField.setFont(new Font("Arial",Font.BOLD,14));
        add(cardTextField);
        
        //creating the label
        JLabel pin =new JLabel("PIN:");
        pin.setFont(new Font("Raleway",Font.BOLD,30));
        //pin.setForeground(Color.WHITE);
        pin.setBounds(155, 220, 300, 40);
        add(pin);
        
        //creating the text box for pin
        pinTextField =new JPasswordField();
        pinTextField.setBounds(320, 220, 250, 30);
        pinTextField.setFont(new Font("Arial",Font.BOLD,14));
        add(pinTextField);
        
        
        //adding buttons
        //setting up the sign in button
        login =new JButton("SIGN IN");
        login.setBounds(300, 310, 100, 35);
        login.setBackground(Color.DARK_GRAY);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);
        
        
        
        //seting up the clear button
        clear =new JButton("CLEAR");
        clear.setBounds(450, 310, 100, 35);
        clear.setBackground(Color.DARK_GRAY);
        clear.setForeground(Color.WHITE);
        clear.addActionListener(this);
        add(clear);
        
        //seting up the clear button
        signup =new JButton("CREATE ACCOUNT");//not using jbutton becase it is globally declared
        signup.setBounds(300, 365, 250, 35);
        signup.setBackground(Color.DARK_GRAY);
        signup.setForeground(Color.WHITE);
        signup.addActionListener(this);
        add(signup);
        
        
        getContentPane().setBackground(Color.BLUE);//setting the background
        setSize(900,480);
        setVisible(true);
        setLocation(350,200);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == clear){//to know he action is perforemed
            cardTextField.setText("");
            pinTextField.setText("");
            
        }else if(ae.getSource() == login){
            Conn conn=new Conn();
            String cardnumber=cardTextField.getText();
            String pinnumber = pinTextField.getText();//its a password field
            String query="select * from login where cardnumber = '"+cardnumber+"'and pin ='"+pinnumber+"'";     
            try{
                ResultSet rs=conn.s.executeQuery(query);
                if(rs.next()){
                    setVisible(false);
                    new Transactions(pinnumber).setVisible(true);
                }else{
                    JOptionPane.showMessageDialog(null,"Incorrect Card no");//to open the dailog box if there is no data
                }
            }catch(Exception e){
                System.out.println(e);
            }
            
        }else if(ae.getSource()== signup){
            setVisible(false);
            new SignupOne().setVisible(true);// to open signupone
        }
        
    }
    public static void main(String[] args){
       new Login();
        
    }
}
