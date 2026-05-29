package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public  class HotelManagementSystem extends JFrame implements ActionListener {
    HotelManagementSystem(){
        //setSize(1366, 565);
        //setLocation(100, 100);
        setBounds(100, 100, 700, 360);
        setLayout(null);
        
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/first.jpg"));
        JLabel image = new JLabel (i1);
        image.setBounds(0, 0,700, 368); 
        add(image); 
       
        JLabel text = new JLabel ("HOTEL MANAGEMENT SYSTEM");
        text.setBounds(12, 270, 200, 40);
        text.setForeground(Color.BLACK);
        text.setFont(new Font("serif", Font.PLAIN,  12));
        image.add(text);
        
        
        JButton next = new JButton("Next"); 
        next.setBounds(530, 250, 150, 50);
        next.setBackground(Color.WHITE);
        next.setForeground(Color.MAGENTA);
        next.addActionListener(this);
        next.setFont(new Font("serif", Font.PLAIN, 24));
        image.add(next);
        
        setVisible(true);
        
        while(true) {
            text.setVisible(false);
            try {
                Thread.sleep(500);                
            } catch (Exception e) {
                e.printStackTrace();
            }
            text.setVisible(true);
            try {
                Thread.sleep(500);                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public void actionPerformed(ActionEvent ae) {
        setVisible(false);
        new Login();
        
    }

    public static void main(String[] args) {
       new HotelManagementSystem();
    }
    
}
