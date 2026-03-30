import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame implements ActionListener {

    JTextField txtFirstName;
    JTextField txtLastName;
    JTextField txtMobile;
    JTextField txtUsername;
    JPasswordField txtPassword;
    JButton btnSubmit;

    public RegistrationForm() {

        setTitle("Registration Form");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Set simple layout
        setLayout(new GridLayout(6, 2, 5, 5));

        // Create components
        txtFirstName = new JTextField();
        txtLastName = new JTextField();
        txtMobile = new JTextField();
        txtUsername = new JTextField();
        txtPassword = new JPasswordField();
        btnSubmit = new JButton("Submit");

        // Add components to frame
        add(new JLabel("First Name:"));
        add(txtFirstName);

        add(new JLabel("Last Name:"));
        add(txtLastName);

        add(new JLabel("Mobile Number:"));
        add(txtMobile);

        add(new JLabel("Username:"));
        add(txtUsername);

        add(new JLabel("Password:"));
        add(txtPassword);

        add(new JLabel("")); // empty space
        add(btnSubmit);

        // Add action to button
        btnSubmit.addActionListener(this);
    }

    // This method runs when button is clicked
    public void actionPerformed(ActionEvent e) {

        String firstName = txtFirstName.getText();
        String lastName = txtLastName.getText();
        String mobile = txtMobile.getText();
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        String message =
                "First Name: " + firstName + "\n" +
                "Last Name: " + lastName + "\n" +
                "Mobile Number: " + mobile + "\n" +
                "Username: " + username + "\n" +
                "Password: " + password;

        JOptionPane.showMessageDialog(this, message);
    }

    public static void main(String[] args) {
        RegistrationForm form = new RegistrationForm();
        form.setVisible(true);
    }
}
