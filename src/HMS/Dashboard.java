package HMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Dashboard extends JFrame implements ActionListener {
    Dashboard(){
        setBounds(0,0,1500,1000);
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/IMG_9620.jpg"));//this for load image file from directory.
        Image i2 = i1.getImage().getScaledInstance(1500,1000,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,1500,1000);
        add(image);

        JLabel text = new JLabel("Welcome to m system.");
        text.setBounds(400,30,1500,70);
        text.setFont(new Font("Arial",Font.BOLD,30));
        image.add(text);

        JMenuBar mb = new JMenuBar();
        mb.setBounds(0,0,1500,30);
        image.add(mb);

        JMenu hotel = new JMenu("HMS"); // it is used to create menu bar in the application.
        mb.add(hotel);
        JMenuItem reception = new JMenuItem("reception");// it is used to add item in the menu
        reception.addActionListener(this);
        hotel.add(reception);

        JMenu admin = new JMenu("Admin");
        mb.add(admin);
        JMenuItem employee = new JMenuItem("Add Employee");
        employee.addActionListener(this);
        admin.add(employee);
        JMenuItem room = new JMenuItem("Add room");
        room.addActionListener(this);
        admin.add(room);
        JMenuItem driver = new JMenuItem("Add Driver");
        driver.addActionListener(this);
        admin.add(driver);


        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }


    public static void main(String[] args) {
        new Dashboard();
    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getActionCommand().equals("Add Employee")){
            new AddEmploye();
        } else if (ae.getActionCommand().equals("Add room")) {
            new AddRoom();
        } else if (ae.getActionCommand().equals("Add Driver")) {
            new AddDriver();
        }else if (ae.getActionCommand().equals("reception")) {
            new Reception();
        }

    }
}
