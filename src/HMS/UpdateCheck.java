package HMS;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateCheck extends JFrame implements ActionListener {

    private JPanel contentPane;
    private JTextField txt_ID;
    private JTextField txt_Room;
    private JTextField txt_Status;
    private JTextField txt_Date;
    private JTextField txt_Time;
    private JTextField txt_Payment;
    JButton btnAdd, btnUpdate;

    Choice c1, c2;

    UpdateCheck() {

        setBounds(500, 200, 950, 500);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblUpdateCheckStatus = new JLabel("Check-In Details");
        lblUpdateCheckStatus.setFont(new Font("Tahoma", Font.PLAIN, 20));
        lblUpdateCheckStatus.setBounds(124, 11, 222, 25);
        contentPane.add(lblUpdateCheckStatus);

//        ImageIcon i1  = new ImageIcon(ClassLoader.getSystemResource("hotel/management/system/icons/nine.jpg"));
//        JLabel l1 = new JLabel(i1);
//        l1.setBounds(450,70,476,270);
//        add(l1);

        JLabel lblNewLabel = new JLabel("ID:");
        lblNewLabel.setBounds(25, 88, 46, 14);
        contentPane.add(lblNewLabel);

        c1 = new Choice();
        try{
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("select * from customer");
            while(rs.next()){
                c1.add(rs.getString("number"));
            }
        }catch(Exception e){ }
        c1.setBounds(248, 85, 140, 20);
        contentPane.add(c1);

        JLabel lblNewLabel_1 = new JLabel("Room Number :");
        lblNewLabel_1.setBounds(25, 129, 107, 14);
        contentPane.add(lblNewLabel_1);


        txt_ID = new JTextField();
        txt_ID.setBounds(248, 126, 140, 20);
        contentPane.add(txt_ID);

        JLabel lblNewLabel_2 = new JLabel("Name : ");
        lblNewLabel_2.setBounds(25, 174, 97, 14);
        contentPane.add(lblNewLabel_2);

        JLabel lblNewLabel_3 = new JLabel("Checked-in :");
        lblNewLabel_3.setBounds(25, 216, 107, 14);
        contentPane.add(lblNewLabel_3);

        JLabel lblNewLabel_4 = new JLabel("Amount Paid (Rs) : ");
        lblNewLabel_4.setBounds(25, 261, 107, 14);
        contentPane.add(lblNewLabel_4);

        JLabel lblNewLabel_5 = new JLabel("Pending Amount (Rs) : ");
        lblNewLabel_5.setBounds(25, 302, 150, 14);
        contentPane.add(lblNewLabel_5);


        txt_Status = new JTextField();
        txt_Status.setBounds(248, 171, 140, 20);
        contentPane.add(txt_Status);
        txt_Status.setColumns(10);

        txt_Date = new JTextField();
        txt_Date.setBounds(248, 216, 140, 20);
        contentPane.add(txt_Date);
        txt_Date.setColumns(10);

        txt_Time = new JTextField();
        txt_Time.setBounds(248, 258, 140, 20);
        contentPane.add(txt_Time);
        txt_Time.setColumns(10);

        txt_Payment = new JTextField();
        txt_Payment.setBounds(248, 299, 140, 20);
        contentPane.add(txt_Payment);
        txt_Payment.setColumns(10);

        btnUpdate = new JButton("Update");
        btnUpdate.addActionListener(this);

        btnUpdate.setBounds(168, 378, 89, 23);
        btnUpdate.setBackground(Color.BLACK);
        btnUpdate.setForeground(Color.WHITE);
        contentPane.add(btnUpdate);

        JButton btnExit = new JButton("Back");
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new Reception().setVisible(true);
                setVisible(false);
            }
        });
        btnExit.setBounds(281, 378, 89, 23);
        btnExit.setBackground(Color.BLACK);
        btnExit.setForeground(Color.WHITE);
        contentPane.add(btnExit);

        btnAdd = new JButton("Check");
        btnAdd.addActionListener(this);

        btnAdd.setBounds(56, 378, 89, 23);
        btnAdd.setBackground(Color.BLACK);
        btnAdd.setForeground(Color.WHITE);
        contentPane.add(btnAdd);

        getContentPane().setBackground(Color.WHITE);

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new UpdateCheck();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAdd) {
            try{
                Conn c = new Conn();
                String id = c1.getSelectedItem();
                ResultSet rs1 = c.s.executeQuery("select * from customer where number = '"+id+"'");

                while(rs1.next()){
                    txt_ID.setText(rs1.getString("room"));
                    txt_Status.setText(rs1.getString("name"));
                    txt_Date.setText(rs1.getString("time"));
                    txt_Time.setText(rs1.getString("deposit"));
                }
            }catch(Exception ee){}

            try{
                String total = "";
                Conn c  = new Conn();
                ResultSet rs2 = c.s.executeQuery("select * from room where room = '"+txt_ID.getText()+"'");
                while(rs2.next()){
                    total = rs2.getString("price");
                }

                String paid = txt_Time.getText();
                int pending = Integer.parseInt(total)- Integer.parseInt(paid);

                txt_Payment.setText(Integer.toString(pending));

            }catch(Exception ee) {}

        } else if (e.getSource() == btnUpdate) {

            try{
                Conn c = new Conn();

                String number = c1.getSelectedItem();
                String room = txt_ID.getText(); //room_number;
                String name = txt_Status.getText(); //name
                String time = txt_Date.getText(); //status;
                String deposit = txt_Time.getText(); //deposit

                c.s.executeUpdate("update customer set room = '"+room+"', name = '"+name+"', time = '"+time+"', deposit = '"+deposit+"' where number = '"+number+"'");

                JOptionPane.showMessageDialog(null, "Data Updated Successfully");
                new Reception().setVisible(true);
                setVisible(false);
            }catch(Exception ee){
                System.out.println(ee);
            }

        }

    }
}
