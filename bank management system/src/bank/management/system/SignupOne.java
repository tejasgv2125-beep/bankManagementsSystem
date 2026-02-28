
package bank;
import javax.swing.*;
import java.awt.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
public class SignupOne extends JFrame implements ActionListener {
    
    
    JLabel formno,personalDetails,name,fname,dob,gender,email,marital,address,city,state,pincode;//creating the JLabel globally 
    JTextField nameTextField,fnameTextField,emailTextField,addressTextField,cityTextField,stateTextField,pinTextField;
    long random;
    JButton next;
    JRadioButton male,female,married,unmarried,other;
    JDateChooser dateChooser;
    SignupOne(){
        
        setLayout(null);//for border layout
        
        Random ran =new Random();//to creatoing the random numbers
        random = Math.abs((ran.nextLong()%9000L)+1000L);//creating the 4 digit number
        
       
        //creating the labels
        //for creating the form one
        formno = new JLabel("Application Form No:"+random);
        formno.setFont(new Font("Osward",Font.BOLD,40));
        formno.setBounds(140, 20, 600, 40);
        add(formno);
        
       
        //creating the label for the presnal details
        personalDetails = new JLabel("page 1:Personal details");
        personalDetails.setFont(new Font("Raleway",Font.BOLD,22));
        personalDetails.setBounds(290, 80, 400, 30);
        add(personalDetails);
        
        
        //creating label for the name
        name = new JLabel("Name:");
        name.setFont(new Font("Raleway",Font.BOLD,22));
        name.setBounds(100, 160, 200, 30);
        add(name);
        
        //creating the textfeild for name
        nameTextField = new JTextField();
        nameTextField.setFont(new Font("Raleway",Font.BOLD,14));
        nameTextField.setBounds(300,160, 300, 30);
        add(nameTextField);
        
        
        
        //creating the fathers name
        fname = new JLabel("Father's Name:");
        fname.setFont(new Font("Raleway",Font.BOLD,22));
        fname.setBounds(100, 200, 200, 30);
        add(fname);
        
        //creating the textfeild
        fnameTextField = new JTextField();
        fnameTextField.setFont(new Font("Raleway",Font.BOLD,14));
        fnameTextField.setBounds(300,200, 300, 30);
        add(fnameTextField);
        
        
        
        //creating the label of the dob
        dob = new JLabel("Date of Birth:");
        dob.setFont(new Font("Raleway",Font.BOLD,22));
        dob.setBounds(100, 240, 200, 30);
        add(dob);
        
        //creating the clLNDER
        dateChooser =new JDateChooser();
        dateChooser.setBounds(300, 240, 300, 30);
        dateChooser.setForeground(new Color(112,111,110));
        add(dateChooser);
        
        
        
        
        //creating the label of the gender
        gender = new JLabel("Gender:");
        gender.setFont(new Font("Raleway",Font.BOLD,22));
        gender.setBounds(100, 280, 200, 30);
        add(gender);
        
        //creating the radiobutton for male
        male = new JRadioButton("male");
        male.setBounds(300, 280, 60, 30);
        male.setBackground(Color.white);
        add(male);
        //creating a radio button for female
        female = new JRadioButton("female");
        female.setBounds(450, 280, 120, 30);
        female.setBackground(Color.white);
        add(female);
        
        //for selecting one radio button
        ButtonGroup gendergroup =new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);
        
                
        
        
        
        
        
        ////crreating the label for the email
        email = new JLabel("Email:");
        email.setFont(new Font("Raleway",Font.BOLD,22));
        email.setBounds(100, 320, 200, 30);
        add(email);
        
        //creating the email textfield
        emailTextField = new JTextField();
        emailTextField.setFont(new Font("Raleway",Font.BOLD,14));
        emailTextField.setBounds(300,320, 300, 30);
        add(emailTextField);
        
        
        
        
        
        //crreating the label for the marital satus
        marital = new JLabel("Marital Status:");
        marital.setFont(new Font("Raleway",Font.BOLD,22));
        marital.setBounds(100, 360, 200, 30);
        add(marital);
        
        //creating a radio button for marital status yes
        married = new JRadioButton("Married");
        married.setBounds(300, 360, 120, 30);
        married.setBackground(Color.white);
        add(married);
        //creating a radio button for unmarried
        unmarried = new JRadioButton("UnMarried");
        unmarried.setBounds(410, 360, 120, 30);
        unmarried.setBackground(Color.white);
        add(unmarried);
         //creating a radio button for unmarried
        other = new JRadioButton("Other");
        other.setBounds(530, 360, 120, 30);
        other.setBackground(Color.white);
        add(other);
        
        //for selecting one radio button
        ButtonGroup maritalgroup =new ButtonGroup();
        maritalgroup.add(married);
        maritalgroup.add(unmarried);
        maritalgroup.add(other);
        
        
        
        
        
        
        //crreating the label for the address
        address = new JLabel("Address:");
        address.setFont(new Font("Raleway",Font.BOLD,22));
        address.setBounds(100, 400, 200, 30);
        add(address);
        
        //creating the address textfield
        addressTextField = new JTextField();
        addressTextField.setFont(new Font("Raleway",Font.BOLD,14));
        addressTextField.setBounds(300,400, 300, 30);
        add(addressTextField);
        
        
        
        //crreating the label for the state
        city = new JLabel("City:");
        city.setFont(new Font("Raleway",Font.BOLD,22));
        city.setBounds(100, 440, 200, 30);
        add(city);
        
        //creating the city text field
        cityTextField = new JTextField();
        cityTextField.setFont(new Font("Raleway",Font.BOLD,14));
        cityTextField.setBounds(300,440, 300, 30);
        add(cityTextField);
        
        
        
        
        //crreating the label for the state
        state = new JLabel("State:");
        state.setFont(new Font("Raleway",Font.BOLD,22));
        state.setBounds(100, 480, 200, 30);
        add(state);
        
        //creating the state text field
        stateTextField = new JTextField();
        stateTextField.setFont(new Font("Raleway",Font.BOLD,14));
        stateTextField.setBounds(300,480, 300, 30);
        add(stateTextField);
        
        
        
        
        pincode = new JLabel("Pincode:");//crreating the label for the pincode
        pincode.setFont(new Font("Raleway",Font.BOLD,22));
        pincode.setBounds(100, 520, 200, 30);
        add(pincode);
        
        //creating the pin textfield
        pinTextField = new JTextField();
        pinTextField.setFont(new Font("Raleway",Font.BOLD,14));
        pinTextField.setBounds(300,520, 300, 30);
        add(pinTextField);

 
                
        //creating the button next
        next =new JButton("Next");
        next.setBounds(620, 660, 80, 35);
        next.setBackground(Color.DARK_GRAY);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,15));
        next.addActionListener(this);
        add(next);
        
        
        
        getContentPane().setBackground(Color.white);//set the background color
        
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
        
    }
    public void actionPerformed(ActionEvent ae)
    {
        String formno = "" + random;
        String name = nameTextField.getText();
        String fname = fnameTextField.getText();
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        String gender=null;
        if(male.isSelected()){
            gender="male";
        }else if(female.isSelected()){
            gender="female";
        }
        
        String email = emailTextField.getText();
        
        String marital=null;
        if(married.isSelected()){
            marital="married";
        }else if(unmarried.isSelected()){
            marital="unmarried";
        }else if(other.isSelected()){
            marital="other";
        }
        
        String address=addressTextField.getText();
        String city=cityTextField.getText();
        String state=stateTextField.getText();
        String pin=pinTextField.getText();
        
           try{
               if(name.equals("")){
                   JOptionPane.showMessageDialog(null, "Name is required");
               }else if(fname.equals("")){
                   JOptionPane.showMessageDialog(null, "father name is required");
                }else if(dob.equals("")){
                   JOptionPane.showMessageDialog(null, " date of birth is required");
                }else if(email.equals("")){
                   JOptionPane.showMessageDialog(null, "email is required");
                }else if(address.equals("")){
                   JOptionPane.showMessageDialog(null, "address is required");
                }else if(city.equals("")){
                   JOptionPane.showMessageDialog(null, "city is required");
                }else if(state.equals("")){
                   JOptionPane.showMessageDialog(null, "state is required");
                }else if(pin.equals("")){
                   JOptionPane.showMessageDialog(null, "pincode is required");
                }else{
                   Conn c=new Conn();
                   String query = "insert into signupone values('"+formno+"','"+name+"','"+fname+"','"+dob+"', '"+gender+"', '"+email+"', '"+marital+"', '"+address+"','"+city+"', '"+state+"', '"+pin+"')"; 
                   c.s.executeUpdate(query);
                   setVisible(false);
                new AadhaarVerificationDB().setVisible(true);
               }
               
               
               
           }catch(Exception e){
               System.out.println(e);
           }
    }
  
      public static void main(String[] args){
          new SignupOne();
      }
 
}
