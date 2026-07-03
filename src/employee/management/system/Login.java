package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField tUserName;
    JPasswordField tPassword;
    JButton loginBtn,backBtn;

    Login(){

        JLabel userName = new JLabel("UserName");
        userName.setBounds(40,20,100,30);
        add(userName);

        tUserName = new JTextField();
        tUserName.setBounds(150,20,150,30);
        add(tUserName);

        JLabel password = new JLabel("Password");
        password.setBounds(40,70,100,30);
        add(password);

        tPassword = new JPasswordField();
        tPassword.setBounds(150,70,150,30);
        add(tPassword);

        loginBtn = new JButton("Login");
        loginBtn.setBounds(150,140,150,30);
        loginBtn.setBackground(Color.BLACK);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.addActionListener(this);
        add(loginBtn);

        backBtn = new JButton("Back");
        backBtn.setBounds(150,180,150,30);
        backBtn.setBackground(Color.BLACK);
        backBtn.setForeground(Color.WHITE);
        backBtn.addActionListener(this);
        add(backBtn);

        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i21 = i11.getImage().getScaledInstance(600,400,Image.SCALE_DEFAULT);
        ImageIcon i31 = new ImageIcon(i21);
        JLabel img2 = new JLabel(i31);
        img2.setBounds(350,10,600,400);
        add(img2);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/LoginB.jpg"));
        Image i2 = i1.getImage().getScaledInstance(600,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0,0,600,300);
        add(img);

       setSize(600,300);
       setLocation(450,200);
       setTitle("Login Page");
       setLayout(null);
       setDefaultCloseOperation(EXIT_ON_CLOSE);
       setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginBtn){
            try{
                String userName = tUserName.getText();
                String password = tPassword.getText();

                Conn conn = new Conn();
                String query = "select * from login where userName = '"+userName+"' and password = '"+password+"'";
                ResultSet resultSet = conn.statement.executeQuery(query);
                if (resultSet.next()){
                    setVisible(false);
                    new Home();
                }else {
                    JOptionPane.showMessageDialog(null,"Invalid username and password");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }else {
            System.exit(90);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
