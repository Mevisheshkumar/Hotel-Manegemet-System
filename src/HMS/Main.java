package HMS;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main extends JFrame implements ActionListener {
    Main() {
        setSize(2000,900); // this is use for set frame size.
//        setLocation(10,10); // this function is use for set location of application.
        setLayout(null); //this for set layout and the default layout is not null.

        //put image on the frame.
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/IMG_9620.jpg"));//this for load image file from directory.
        Image i2 = i1.getImage().getScaledInstance(2000,900,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,2000,900);
        add(image);

        // put text on the frame
        JLabel text = new JLabel("Hotel Management System");
        text.setBounds(0,0,500,300);
        text.setForeground(Color.green);
        text.setFont(new Font("Arial",Font.BOLD,40));
        image.add(text);

        JButton next = new JButton("Next");
        next.setBounds(1150,450,150,50);
        next.setFont(new Font("arial",Font.BOLD,20));
        next.addActionListener(this);
        image.add(next);


        setVisible(true);
        // add dipper functionality using infinite loop and try catch block.

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new Main();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        setVisible(false);
        new Login();
    }
}
