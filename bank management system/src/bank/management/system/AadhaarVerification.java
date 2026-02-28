/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bank;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class AadhaarVerification extends JFrame implements ActionListener {
    JTextField aadhaarField, mobileField, otpField;
    JButton verifyAadhaarButton, sendOTPButton, verifyOTPButton;
    String generatedOTP;

    AadhaarVerification() {
        setTitle("Aadhaar Mobile Verification");
        setLayout(null);

        JLabel aadhaarLabel = new JLabel("Enter Aadhaar No:");
        aadhaarLabel.setBounds(50, 50, 150, 30);
        add(aadhaarLabel);

        aadhaarField = new JTextField();
        aadhaarField.setBounds(200, 50, 150, 30);
        add(aadhaarField);

        JLabel mobileLabel = new JLabel("Enter Mobile No:");
        mobileLabel.setBounds(50, 100, 150, 30);
        add(mobileLabel);

        mobileField = new JTextField();
        mobileField.setBounds(200, 100, 150, 30);
        add(mobileField);

        verifyAadhaarButton = new JButton("Verify Aadhaar");
        verifyAadhaarButton.setBounds(50, 150, 150, 30);
        verifyAadhaarButton.addActionListener(this);
        add(verifyAadhaarButton);

        sendOTPButton = new JButton("Send OTP");
        sendOTPButton.setBounds(220, 150, 150, 30);
        sendOTPButton.addActionListener(this);
        sendOTPButton.setEnabled(false);
        add(sendOTPButton);

        JLabel otpLabel = new JLabel("Enter OTP:");
        otpLabel.setBounds(50, 200, 150, 30);
        add(otpLabel);

        otpField = new JTextField();
        otpField.setBounds(200, 200, 150, 30);
        otpField.setEnabled(false);
        add(otpField);

        verifyOTPButton = new JButton("Verify OTP");
        verifyOTPButton.setBounds(50, 250, 150, 30);
        verifyOTPButton.addActionListener(this);
        verifyOTPButton.setEnabled(false);
        add(verifyOTPButton);

        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == verifyAadhaarButton) {
            String aadhaarNo = aadhaarField.getText();
            String mobileNo = mobileField.getText();

            if (aadhaarNo.length() != 12) {
                JOptionPane.showMessageDialog(null, "Invalid Aadhaar Number");
                return;
            }
            if (mobileNo.length() != 10) {
                JOptionPane.showMessageDialog(null, "Invalid Mobile Number");
                return;
            }

            // Mock UIDAI API Call - You need to replace this with actual integration
            boolean isLinked = mockUIDAIVerification(aadhaarNo, mobileNo);

            if (isLinked) {
                JOptionPane.showMessageDialog(null, "Mobile Number Verified with Aadhaar!");
                sendOTPButton.setEnabled(true);
            } else {
                JOptionPane.showMessageDialog(null, "Mobile Number NOT linked to Aadhaar!");
            }
        }

        if (ae.getSource() == sendOTPButton) {
            generatedOTP = generateOTP();
            sendOTPToMobile(mobileField.getText(), generatedOTP);
            JOptionPane.showMessageDialog(null, "OTP Sent Successfully!");
            otpField.setEnabled(true);
            verifyOTPButton.setEnabled(true);
        }

        if (ae.getSource() == verifyOTPButton) {
            if (otpField.getText().equals(generatedOTP)) {
                JOptionPane.showMessageDialog(null, "OTP Verified Successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Invalid OTP, Please Try Again!");
            }
        }
    }

    private boolean mockUIDAIVerification(String aadhaarNo, String mobileNo) {
        // This is a MOCK function. Replace with actual UIDAI API integration.
        return aadhaarNo.endsWith("1234") && mobileNo.startsWith("98"); // Sample logic
    }

    private String generateOTP() {
        Random rand = new Random();
        int otp = 100000 + rand.nextInt(900000);
        return String.valueOf(otp);
    }

    private void sendOTPToMobile(String mobileNo, String otp) {
        System.out.println("Sending OTP " + otp + " to mobile number: " + mobileNo);
        // Integrate your SMS Gateway API here
    }

    public static void main(String[] args) {
        new AadhaarVerification();
    }
}
