package HMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class AddEmploye extends JFrame implements ActionListener {

    JTextField tfname, tfage, tfphn, tfsalary, tfemail;
    JRadioButton rbmale, rbfemale;
    JButton submit;
    JComboBox cbjob;

    AddEmploye() {
        setLayout(null);

        JLabel lbname = new JLabel("Name :-");
        lbname.setBounds(60,30,120,30);
        lbname.setFont(new Font("arial",Font.BOLD,17));
        add(lbname);

        tfname = new JTextField();
        tfname.setBounds(200,30,150,30);
        add(tfname);

        JLabel lbage = new JLabel("Age :-");
        lbage.setBounds(60,80,120,30);
        lbage.setFont(new Font("arial",Font.BOLD,17));
        add(lbage);

        tfage = new JTextField();
        tfage.setBounds(200,80,150,30);
        add(tfage);

        JLabel lbgender = new JLabel("Gender :-");
        lbgender.setBounds(60,130,120,30);
        lbgender.setFont(new Font("arial",Font.BOLD,17));
        add(lbgender);

        rbmale = new JRadioButton("Male");
        rbmale.setBounds(200,130,70,30);
        rbmale.setFont(new Font("arial",Font.BOLD,15));
        add(rbmale);

        rbfemale = new JRadioButton("Female");
        rbfemale.setBounds(280,130,70,30);
        rbfemale.setFont(new Font("arial",Font.BOLD,15));
        add(rbfemale);

        ButtonGroup bg = new ButtonGroup();
        bg.add(rbmale);
        bg.add(rbfemale);

        JLabel lbjob = new JLabel("Job :-");
        lbjob.setBounds(60,180,120,30);
        lbjob.setFont(new Font("arial",Font.BOLD,17));
        add(lbjob);

        String str[] = {"Front Desk Clerks","Porters","Housekeeping","Kitchen Staff","Room Service","Waiter/Waitress","Manager","Accountant","Chef"};
        cbjob = new JComboBox(str);
        cbjob.setBounds(200,180,150,30);
        add(cbjob);

        JLabel lbsalary = new JLabel("Salary :-");
        lbsalary.setBounds(60,230,120,30);
        lbsalary.setFont(new Font("arial",Font.BOLD,17));
        add(lbsalary);

        tfsalary = new JTextField();
        tfsalary.setBounds(200,230,150,30);
        add(tfsalary);

        JLabel lbphn = new JLabel("Phone :-");
        lbphn.setBounds(60,280,120,30);
        lbphn.setFont(new Font("arial",Font.BOLD,17));
        add(lbphn);

        tfphn = new JTextField();
        tfphn.setBounds(200,280,150,30);
        add(tfphn);

        JLabel lbemail = new JLabel("Email :-");
        lbemail.setBounds(60,330,120,30);
        lbemail.setFont(new Font("arial",Font.BOLD,17));
        add(lbemail);

        tfemail = new JTextField();
        tfemail.setBounds(200,330,150,30);
        add(tfemail);

        submit = new JButton("Submit");
        submit.setBounds(200,430,250,30);
        submit.addActionListener(this);
        add(submit);



        getContentPane().setBackground(Color.WHITE);
        setBounds(350,200,850,540);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new AddEmploye();

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String name = tfname.getText();
        String age = tfage.getText();
        String salary = tfsalary.getText();
        String phone = tfphn.getText();
        String email = tfemail.getText();

        String gender  = null;

        if (name.equals("")) {
            JOptionPane.showMessageDialog(null, "Name should not be empty.");
            return;
        }

        if (rbmale.isSelected()) {
            gender = "Male";
        } else if (rbfemale.isSelected()) {
            gender = "Female";
        }

        String job = (String) cbjob.getSelectedItem();
        try {
            Conn c = new Conn();

            String query = "insert into employee1 value('"+name+"','"+age+"','"+salary+"','"+gender+"','"+job+"','"+email+"','"+phone+"')";

            c.s.executeQuery(query);

            JOptionPane.showMessageDialog(null, "Employee added successfully");

            setVisible(false);

        }catch (Exception ev) {
            ev.printStackTrace();
        }
    }
}
