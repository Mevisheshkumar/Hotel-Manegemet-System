package HMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame  implements ActionListener {
    JTextField username , password;
    JButton login, cancel;

    Login() {

        getContentPane().setBackground(Color.white);//this is set our main screen color

        setLayout(null);

        //this is for setting the text and textarea for username
        JLabel user = new JLabel("UserName :- ");
        user.setBounds(40,20,100,30);
        add(user);
        username = new JTextField();
        username.setBounds(150,20,100,30);
        add(username);

        //this is for seting the text and textarea for password
        JLabel pass = new JLabel("Password :- ");
        pass.setBounds(40,70,100,30);
        add(pass);
        password = new JTextField();
        password.setBounds(150,70,100,30);
        add(password);

        //this is for button
        login = new JButton("Login");
        login.setBounds(40,150,120,30);
        login.addActionListener(this);
        add(login);
        cancel = new JButton("Cancel");
        cancel.setBounds(180,150,120,30);
        cancel.addActionListener(this);
        add(cancel);

        //add image for the user
        setBounds(500,400,600,300);
        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new Login();
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == login) {
            String user = username.getText();
            String pass = password.getText();

            try {
                Conn c = new Conn();

                String query = "select * from login where usernmae = '" + user + "' and password = '" + pass + "'";

                ResultSet rs = c.s.executeQuery(query);

                if (rs.next()) {
                    setVisible(false);
                    new Dashboard();

                }else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password");
                    setVisible(false);
                }

            }catch (Exception e) {
                e.printStackTrace();
            }

        }else if (ae.getSource() == cancel) {
            setVisible(false);
        }
    }
}