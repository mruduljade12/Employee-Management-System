package employee.management.system;

import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JFrame {

    SplashScreen(){

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/front.gif"));
        Image i2 = i1.getImage().getScaledInstance(1170,650, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0,0,1170,650);
        add(img);

        setSize(1170,650);
        setResizable(false);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocation(200,50);
        setVisible(true);

        try{
            Thread.sleep(5500);
            setVisible(false);
            new Login();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new SplashScreen();
    }
}
