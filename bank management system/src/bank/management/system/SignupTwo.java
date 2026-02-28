
package bank;
import javax.swing.*;
import java.awt.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;
public class SignupTwo extends JFrame implements ActionListener {
    
    JComboBox religion,category,income,education,occupation;
    JTextField pan,aadhar;
    JButton next;
    JRadioButton syes,sno,eyes,eno;
    String formno;
    SignupTwo(String formno ){
        this.formno = formno;
        setLayout(null);//for border layout
        
        setTitle("New Account Application - PAGE 2");
       
        //creating the labels
        
        
       
        //creating the label for the ADDITIONAL details
        JLabel additionalDetails = new JLabel("page 2:Additional details");
        additionalDetails.setFont(new Font("Raleway",Font.BOLD,22));
        additionalDetails.setBounds(290, 80, 400, 30);
        add(additionalDetails);
        
        
        //creating label for the name
        JLabel religionGroup = new JLabel("Religion:");
        religionGroup.setFont(new Font("Raleway",Font.BOLD,22));
        religionGroup.setBounds(100, 160, 200, 30);
        add(religionGroup);
        
        
        //creating the combobox of the religion
        String valReligion[]={"Hindu","Muslim","Christian","Sikh","Jain","Other"};
        religion=new JComboBox(valReligion);
        religion.setBounds(300,160, 300, 30);
        religion.setBackground(Color.LIGHT_GRAY);
        add(religion);
        
        
        
        
        
        
        //creating the fathers name
        JLabel categoryGroup = new JLabel("Category:");
        categoryGroup.setFont(new Font("Raleway",Font.BOLD,22));
        categoryGroup.setBounds(100, 200, 200, 30);
        add(categoryGroup);
        //creating the cobo box for the category
        String valCategory[]={"General","OBC","SC","ST","Other"};
        category=new JComboBox(valCategory);
        category.setBounds(300,200, 300, 30);
        category.setBackground(Color.LIGHT_GRAY);
        add(category);
        
        
        
        //creating the label of the dob
        JLabel incomeGroup = new JLabel("Income:");
        incomeGroup.setFont(new Font("Raleway",Font.BOLD,22));
        incomeGroup.setBounds(100, 240, 200, 30);
        add(incomeGroup);
        //creating the combobox for income
        String incomeCategory[]={"NULL","<1,50,000","<2,50,000","<5,00,000","upto 10,00,000"};
        income=new JComboBox(incomeCategory);
        income.setBounds(300,240, 300, 30);
        income.setBackground(Color.WHITE);
        add(income);
        

        
        
        
        
        //creating the label of the gender
        JLabel educational = new JLabel("Educational");
        educational.setFont(new Font("Raleway",Font.BOLD,22));
        educational.setBounds(100, 300, 200, 30);
        add(educational);

        
        
        ////crreating the label for the email
        JLabel qualificationgroup = new JLabel("Qualification:");
        qualificationgroup.setFont(new Font("Raleway",Font.BOLD,22));
        qualificationgroup.setBounds(100, 320, 200, 30);
        add(qualificationgroup);
        // creating the combobox  for the educational qualification
        String educationValues[]={"Non-Graduate","Graduate","Post-Graduation","Doctrate","other"};
        education=new JComboBox(educationValues);
        education.setBounds(300,320, 300, 30);
        education.setBackground(Color.WHITE);
        add(education);
       
        
        
        
        
        //crreating the label for the marital satus
        JLabel occupationalgroup = new JLabel("Occupation:");
        occupationalgroup.setFont(new Font("Raleway",Font.BOLD,22));
        occupationalgroup.setBounds(100, 360, 200, 30);
        add(occupationalgroup);
        
        // creating the combobox  for the educational qualification
        String occupationValues[]={"Salaried","Self-Employed","Bussiness","Student","Retired"};
        occupation=new JComboBox(occupationValues);
        occupation.setBounds(300,360, 300, 30);
        occupation.setBackground(Color.WHITE);
        add(occupation);
        
        
        
        
        
        
        
        
        //crreating the label for the address
        JLabel panNo = new JLabel("Pan No:");
        panNo.setFont(new Font("Raleway",Font.BOLD,22));
        panNo.setBounds(100, 400, 200, 30);
        add(panNo);
        
        //creating the address textfield
        pan = new JTextField();
        pan.setFont(new Font("Raleway",Font.BOLD,14));
        pan.setBounds(300,400, 300, 30);
        add(pan);
        
        
        
        
        
        
        
        
        //crreating the label for the state
        JLabel seniorCitizen = new JLabel("Senior Citizen:");
        seniorCitizen.setFont(new Font("Raleway",Font.BOLD,22));
        seniorCitizen.setBounds(100, 480, 200, 30);
        add(seniorCitizen);
        //creating the radio button for yes
        syes = new JRadioButton("Yes");
        syes.setBounds(300, 480, 60, 30);
        syes.setBackground(Color.white);
        add(syes);
        //creating a radio button for unmarried
        sno = new JRadioButton("no");
        sno.setBounds(370, 480, 100, 30);
        sno.setBackground(Color.white);
        add(sno);
        //for selecting one radio button
        ButtonGroup seniorgroup =new ButtonGroup();
        seniorgroup.add(syes);
        seniorgroup.add(sno);
        
        
        
        
        
        
        JLabel existingAccount = new JLabel("Existing Account:");//crreating the label for the pincode
        existingAccount.setFont(new Font("Raleway",Font.BOLD,22));
        existingAccount.setBounds(100, 520, 200, 30);
        add(existingAccount);
        
        eyes = new JRadioButton("Yes");
        eyes.setBounds(300, 520, 60, 30);
        eyes.setBackground(Color.white);
        add(eyes);
        //creating a radio button for unmarried
        eno = new JRadioButton("No");
        eno.setBounds(370, 520, 100, 30);
        eno.setBackground(Color.white);
        add(eno);
        //for selecting one radio button
        ButtonGroup existingaccountgroup =new ButtonGroup();
        existingaccountgroup.add(syes);
        existingaccountgroup.add(sno);

 
                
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
        String sreligion = (String) religion.getSelectedItem();//converting the object into the string
        String scategory = (String) category.getSelectedItem();
        String sincome = (String) income.getSelectedItem();
        String seducation = (String) education.getSelectedItem();// to store in the data base we convert into a string
        String soccupation = (String) occupation.getSelectedItem();// to store in the data base we convert into a string
        String span=pan.getText();
        String saadhar=aadhar.getText();
        String sseniorCitizen=null;
        if(syes.isSelected()){
            sseniorCitizen="Yes";
        }else if(sno.isSelected()){
            sseniorCitizen="no";
        }
        
        String sExistisingAccount=null;
        if(eyes.isSelected()){
            sExistisingAccount="Yes";
        }else if(eno.isSelected()){
            sExistisingAccount="no";
        }
        
       
           try{
               if(sreligion.equals("")){
                   JOptionPane.showMessageDialog(null, "religion is required");
               }else if(scategory.equals("")){
                   JOptionPane.showMessageDialog(null, "catagory  name is required");
                }else if(sincome.equals("")){
                   JOptionPane.showMessageDialog(null, " income of birth is required");
                }else if(seducation.equals("")){
                   JOptionPane.showMessageDialog(null, "education qualification is required");
                }else if(soccupation.equals("")){
                   JOptionPane.showMessageDialog(null, "occupation is required");
                }else if(span.equals("")){
                   JOptionPane.showMessageDialog(null, "pan is required");
                }else if(saadhar.equals("")){
                   JOptionPane.showMessageDialog(null, "aadhar is required");
                }else{
                   Conn c=new Conn();
               String query = "insert into signuptwo values('"+formno+"','"+sreligion+"','"+scategory+"','"+sincome+"', '"+seducation+"', '"+soccupation+"', '"+span+"', '"+saadhar+"','"+sseniorCitizen+"', '"+sExistisingAccount+"')"; 
               c.s.executeUpdate(query);
                setVisible(false);
                new SignupThree(formno).setVisible(true);
               }
               }catch(Exception e){
               System.out.println(e);
           }
    }
  
      public static void main(String[] args){
          new SignupTwo("");
      }
 
}
