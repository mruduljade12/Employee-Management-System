package employee.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class DeleteEmployee extends JFrame implements ActionListener {
    Choice choiceEmp;
    JButton search,delete,back;
    JLabel name1,salary1,education1,post1;

    DeleteEmployee(){
        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/rback.png"));
        Image i12 = i11.getImage().getScaledInstance(900,500,Image.SCALE_DEFAULT);
        ImageIcon i13 = new ImageIcon(i12);
        JLabel imgBack = new JLabel(i13);
        imgBack.setBounds(0,0,900,500);
        add(imgBack);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/delete.png"));
        Image i2 = i1.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(600,75,300,300);
        imgBack.add(img);

        JLabel title = new JLabel("Delete Employee By Id");
        title.setFont(new Font("SAN_SERIF",Font.BOLD,30));
        title.setBounds(250,30,400,50);
        imgBack.add(title);

        JLabel id = new JLabel("Employee Id");
        id.setBounds(100,120,200,30);
        id.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        imgBack.add(id);

        choiceEmp = new Choice();
        choiceEmp.setBounds(350,120,200,30);
        imgBack.add(choiceEmp);

        try {
            Conn conn = new Conn();
            ResultSet resultSet = conn.statement.executeQuery("select * from employee");
            while (resultSet.next()){
                choiceEmp.add(resultSet.getString("empId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel name = new JLabel("Employee Name");
        name.setBounds(100,160,200,30);
        name.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        imgBack.add(name);

        name1 = new JLabel("----");
        name1.setBounds(350,160,200,30);
        name1.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        imgBack.add(name1);

        JLabel salary = new JLabel("Employee Salary");
        salary.setBounds(100,200,200,30);
        salary.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        imgBack.add(salary);

        salary1 = new JLabel("----");
        salary1.setBounds(350,200,200,30);
        salary1.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        imgBack.add(salary1);

        JLabel education = new JLabel("Employee Education");
        education.setBounds(100,240,200,30);
        education.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        imgBack.add(education);

        education1 = new JLabel("----");
        education1.setBounds(350,240,200,30);
        education1.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        imgBack.add(education1);

        JLabel post = new JLabel("Employee Post");
        post.setBounds(100,280,200,30);
        post.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        imgBack.add(post);

        post1 = new JLabel("----");
        post1.setBounds(350,280,200,30);
        post1.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        imgBack.add(post1);

        search = new JButton("Search");
        search.setBounds(100,330,100,30);
        search.setBackground(Color.black);
        search.setForeground(Color.white);
        search.addActionListener(this);
        imgBack.add(search);

        delete = new JButton("Delete");
        delete.setBounds(275,330,100,30);
        delete.setBackground(Color.black);
        delete.setForeground(Color.white);
        delete.addActionListener(this);
        imgBack.add(delete);

        back = new JButton("Back");
        back.setBounds(450,330,100,30);
        back.setBackground(Color.black);
        back.setForeground(Color.white);
        back.addActionListener(this);
        imgBack.add(back);

        setSize(900,500);
        setLocation(300,100);
        setLayout(null);
        setTitle("Delete Employee Panel");
        setResizable(false);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == search){
            String query = "select * from employee where empId = '"+choiceEmp.getSelectedItem()+"'";
            try {
                Conn conn = new Conn();
                ResultSet resultSet = conn.statement.executeQuery(query);
                while (resultSet.next()){
                    name1.setText(resultSet.getString("name"));
                    salary1.setText(resultSet.getString("salary"));
                    education1.setText(resultSet.getString("education"));
                    post1.setText(resultSet.getString("post"));
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == delete) {
            try{
                Conn cn = new Conn();
                String deleteQuery = "delete from employee where empId = '"+choiceEmp.getSelectedItem()+"'";
                cn.statement.executeUpdate(deleteQuery);
                JOptionPane.showMessageDialog(null,"Employee Deleted Successfully");
                setVisible(false);
                new Home();
            }catch (Exception ex){
                ex.printStackTrace();
            }
        } else {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new DeleteEmployee();
    }
}
