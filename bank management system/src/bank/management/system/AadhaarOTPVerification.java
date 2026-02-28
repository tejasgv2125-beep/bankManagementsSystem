
package bank;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class AadhaarOTPVerification extends JFrame implements ActionListener {
    JTextField aadhaarField, mobileField, otpField;
    JButton sendOTPButton, verifyOTPButton;
    String generatedOTP;

    AadhaarOTPVerification() {
        setTitle("Aadhaar OTP Verification");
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

        sendOTPButton = new JButton("Send OTP");
        sendOTPButton.setBounds(50, 150, 150, 30);
        sendOTPButton.addActionListener(this);
        add(sendOTPButton);

        JLabel otpLabel = new JLabel("Enter OTP:");
        otpLabel.setBounds(50, 200, 150, 30);
        add(otpLabel);

        otpField = new JTextField();
        otpField.setBounds(200, 200, 150, 30);
        add(otpField);

        verifyOTPButton = new JButton("Verify OTP");
        verifyOTPButton.setBounds(50, 250, 150, 30);
        verifyOTPButton.addActionListener(this);
        add(verifyOTPButton);

        setSize(400, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == sendOTPButton) {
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

            generatedOTP = generateOTP();
            sendOTPToMobile(mobileNo, generatedOTP);
            JOptionPane.showMessageDialog(null, "OTP Sent Successfully!");
        }

        if (ae.getSource() == verifyOTPButton) {
            String enteredOTP = otpField.getText();
            if (enteredOTP.equals(generatedOTP)) {
                JOptionPane.showMessageDialog(null, "OTP Verified Successfully!");
            } else {
                JOptionPane.showMessageDialog(null, "Invalid OTP, Please Try Again!");
            }
        }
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
        new AadhaarOTPVerification();
    }
}
