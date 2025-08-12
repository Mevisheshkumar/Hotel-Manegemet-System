package HMS;

import com.sun.jdi.connect.spi.Connection;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class NewCustomer extends JFrame implements ActionListener{

    Connection conn = null;
    PreparedStatement pst = null;
    private JTextField t1,t2,t3,t4,t6;
    private JLabel t5;
    JComboBox comboBox;
    JRadioButton r1,r2;
    Choice c1;

    NewCustomer() throws SQLException {

        setBounds(530, 200, 850, 550);
        JPanel contentPane = new JPanel();
        setContentPane(contentPane);
        contentPane.setLayout(null);

//        ImageIcon i1  = new ImageIcon(ClassLoader.getSystemResource("hotel/management/system/icons/fifth.png"));
//        Image i3 = i1.getImage().getScaledInstance(300, 400,Image.SCALE_DEFAULT);
//        ImageIcon i2 = new ImageIcon(i3);
//        JLabel l1 = new JLabel(i2);
//        l1.setBounds(480,10,300,500);
//        add(l1);

        JLabel lblName = new JLabel("NEW CUSTOMER FORM");
        lblName.setFont(new Font("Yu Mincho", Font.PLAIN, 20));
        lblName.setBounds(118, 11, 260, 53);
        contentPane.add(lblName);

        JLabel lblId = new JLabel("ID :");
        lblId.setBounds(35, 76, 200, 14);
        contentPane.add(lblId);

        comboBox = new JComboBox(new String[] {"Passport", "Aadhaar Card", "Voter Id", "Driving license"});
        comboBox.setBounds(271, 73, 150, 20);
        contentPane.add(comboBox);

        JLabel l2 = new JLabel("Number :");
        l2.setBounds(35, 111, 200, 14);
        contentPane.add(l2);

        t1 = new JTextField();
        t1.setBounds(271, 111, 150, 20);
        contentPane.add(t1);
        t1.setColumns(10);

        JLabel lblName_1 = new JLabel("Name :");
        lblName_1.setBounds(35, 151, 200, 14);
        contentPane.add(lblName_1);

        t2 = new JTextField();
        t2.setBounds(271, 151, 150, 20);
        contentPane.add(t2);
        t2.setColumns(10);


        JLabel lblGender = new JLabel("Gender :");
        lblGender.setBounds(35, 191, 200, 14);
        contentPane.add(lblGender);

        r1 = new JRadioButton("Male");
        r1.setFont(new Font("Raleway", Font.BOLD, 14));
        r1.setBackground(Color.WHITE);
        r1.setBounds(271, 191, 80, 12);
        add(r1);

        r2 = new JRadioButton("Female");
        r2.setFont(new Font("Raleway", Font.BOLD, 14));
        r2.setBackground(Color.WHITE);
        r2.setBounds(350, 191, 100, 12);
        add(r2);

        JLabel lblCountry = new JLabel("Country :");
        lblCountry.setBounds(35, 231, 200, 14);
        contentPane.add(lblCountry);

        JLabel lblReserveRoomNumber = new JLabel("Room Number :");
        lblReserveRoomNumber.setBounds(35, 274, 200, 14);
        contentPane.add(lblReserveRoomNumber);

        c1 = new Choice();
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from room where available = 'available'");
            while(rs.next()){
                c1.add(rs.getString("room"));
            }
        }catch(Exception e){ }
        c1.setBounds(271, 274, 150, 20);
        contentPane.add(c1);

        JLabel lblCheckInStatus = new JLabel("Checked-In :");
        lblCheckInStatus.setBounds(35, 316, 200, 14);
        add(lblCheckInStatus);
        LocalDate date = LocalDate.now();

//        JLabel checkin = new JLabel(" "+date);
//        checkin.setBounds(271,231,150,20);
//        contentPane.add(checkin);

        JLabel lblDeposite = new JLabel("Deposit :");
        lblDeposite.setBounds(35, 359, 200, 14);
        contentPane.add(lblDeposite);


        t3 = new JTextField();
        t3.setBounds(271, 231, 150, 20);
        contentPane.add(t3);
        t3.setColumns(10);

        //check in date
        t5 = new JLabel(""+date);
        t5.setBounds(271, 316, 150, 20);
        contentPane.add(t5);

        // for deposit
        t6 = new JTextField();
        t6.setBounds(271, 359, 150, 20);
        contentPane.add(t6);
        t6.setColumns(10);

        JButton btnNewButton = new JButton("Add");
        btnNewButton.addActionListener(this);

        btnNewButton.setBounds(100, 430, 120, 30);
        btnNewButton.setBackground(Color.BLACK);
        btnNewButton.setForeground(Color.WHITE);
        contentPane.add(btnNewButton);

        JButton btnExit = new JButton("Back");
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Reception().setVisible(true);
                setVisible(false);
            }
        });
        btnExit.setBounds(260, 430, 120, 30);
        btnExit.setBackground(Color.BLACK);
        btnExit.setForeground(Color.WHITE);
        contentPane.add(btnExit);

        getContentPane().setBackground(Color.WHITE);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
    public static void main(String[] args) throws SQLException {

        new NewCustomer();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
            Conn c = new Conn();
            String radio = null;

            if(r1.isSelected()){
                radio = "Male";
            }
            else if(r2.isSelected()){
                radio = "Female";
            }

        String id = (String)comboBox.getSelectedItem();
        String number =  t1.getText();
        String name =  t2.getText();
        String gender =  radio;
        String country =  t3.getText();
        String room = c1.getSelectedItem();
        String time =  t5.getText();
        String deposit =  t6.getText();

            try{

                String q1 = "insert into customer values('"+id+"','"+number+"','"+name+"','"+gender+"','"+country+"','"+room+"','"+time+"','"+deposit+"')";
                String q2 = "update room set available = 'Occupied' where room = "+room;
                c.s.executeUpdate(q1);
                c.s.executeUpdate(q2);


                JOptionPane.showMessageDialog(null, "Data Inserted Successfully");
                new Reception().setVisible(true);
                setVisible(false);
            }catch(SQLException e1) {
                System.out.println(e1.getMessage());
            }catch(NumberFormatException s) {
                JOptionPane.showMessageDialog(null, "Please enter a valid Number");
            }
    }
}
