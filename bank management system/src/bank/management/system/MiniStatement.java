
package bank;
import javax.swing.*;
import java.awt.*;//for image icon
import java.awt.event.*;//for action listner
import java.sql.*;
public class MiniStatement extends JFrame{
    MiniStatement(String pinnumber){
    setTitle("MINI STATEMENT");
    
    setLayout(null);
    
    JLabel mini=new JLabel();
    mini.setBounds(20, 140, 400, 200);
    add(mini);
    
    JLabel bank = new JLabel("HDFC BANK");
    bank.setForeground(Color.BLACK);
    bank.setFont(new Font("System", Font.BOLD, 30));
    bank.setBounds(105, 20, 300, 30);
    add(bank);
    
    JLabel balance = new JLabel();
    balance.setBounds(20, 400, 300, 20);
    add(balance);
    
    JLabel card = new JLabel("");
    card.setBounds(20, 80, 300, 20);
    add(card);
    try{
        Conn conn = new Conn();
        ResultSet rs =conn.s.executeQuery("select * from login where pin='"+pinnumber+"'");
        while(rs.next()){
            card.setText("Card Number: "+ rs.getString("cardnumber").substring(0, 4)  + "XXXXXXXX" + rs.getString("cardnumber").substring(12));
        }
    }catch(Exception e){
        System.out.println(e);
    }
    try{
        Conn conn=new Conn();
        int bal =0;
        ResultSet rs=conn.s.executeQuery("select * from bank where pin ='"+pinnumber+"'");
        while(rs.next()){
            mini.setText(mini.getText()+"<html>"+rs.getString("date")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("type")+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+rs.getString("amount")+"<br><br><html>");
            if (rs.getString("type").equals("Deposit")){
                bal+=Integer.parseInt(rs.getString("amount"));
                //bal+= Integer.parseInt(rs.getString("amount"));
            }else{
                bal -= Integer.parseInt(rs.getString("amount"));
            }
        }
        balance.setText("Your current account balance is Rs"+bal);
    }catch(Exception e){
        System.out.println(e);
    }
    
    
    
   
    
    getContentPane().setBackground(Color.WHITE);
    setSize(400, 600);
    setLocation(20, 20);
    //setUndecorated(true);
    setVisible(true);
    }
 
    
     public static void main(String[] args){
         new MiniStatement("");
     }
    
}
