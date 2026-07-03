package employee.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateEmployee extends JFrame implements ActionListener{
    JTextField tfName,tAddress,tPhone,tEducation,tEmail,tSalary,tPost;
    String number;
    JLabel tEmpId;
    JButton add,back;

    UpdateEmployee(String number){
        this.number = number;
        getContentPane().setBackground(new Color(163,255,188));

        JLabel heading = new JLabel("Add Employee Detail");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("serif",Font.BOLD,25));
        add(heading);

        JLabel name = new JLabel("Name");
        name.setBounds(50,150,150,30);
        name.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(name);

        JLabel tname = new JLabel();
        tname.setBounds(200,150,150,30);
        tname.setBackground(new Color(177,252,197));
        add(tname);

        JLabel fName = new JLabel("Father's Name");
        fName.setBounds(400,150,150,30);
        fName.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(fName);

        tfName = new JTextField();
        tfName.setBounds(600,150,150,30);
        tfName.setBackground(new Color(177,252,197));
        add(tfName);

        JLabel dob = new JLabel("Date Of Birth");
        dob.setBounds(50,200,150,30);
        dob.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(dob);

        JLabel tdop = new JLabel();
        tdop.setBounds(200,200,150,30);
        tdop.setBackground(new Color(177,252,197));
        add(tdop);

        JLabel salary = new JLabel("Salary");
        salary.setBounds(400,200,150,30);
        salary.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(salary);

        tSalary = new JTextField();
        tSalary.setBounds(600,200,150,30);
        tSalary.setBackground(new Color(177,252,197));
        add(tSalary);

        JLabel address = new JLabel("Address");
        address.setBounds(50,250,150,30);
        address.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(address);

        tAddress = new JTextField();
        tAddress.setBounds(200,250,150,30);
        tAddress.setBackground(new Color(177,252,197));
        add(tAddress);

        JLabel phone = new JLabel("Phone no");
        phone.setBounds(400,250,150,30);
        phone.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(phone);

        tPhone = new JTextField();
        tPhone.setBounds(600,250,150,30);
        tPhone.setBackground(new Color(177,252,197));
        add(tPhone);

        JLabel email = new JLabel("Email");
        email.setBounds(50,300,150,30);
        email.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(email);

        tEmail = new JTextField();
        tEmail.setBounds(200,300,150,30);
        tEmail.setBackground(new Color(177,252,197));
        add(tEmail);

        JLabel education = new JLabel("Highest Education");
        education.setBounds(400,300,150,30);
        education.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(education);

        tEducation = new JTextField();
        tEducation.setBounds(600,300,150,30);
        tEducation.setBackground(new Color(177,252,197));
        add(tEducation);

        JLabel adhar = new JLabel("Adhar Number");
        adhar.setBounds(50,350,150,30);
        adhar.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(adhar);

        JLabel tAdhar = new JLabel();
        tAdhar.setBounds(200,350,150,30);
        tAdhar.setBackground(new Color(177,252,197));
        add(tAdhar);

        JLabel post = new JLabel("Post");
        post.setBounds(400,350,150,30);
        post.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(post);

        tPost = new JTextField();
        tPost.setBounds(600,350,150,30);
        tPost.setBackground(new Color(177,252,197));
        add(tPost);

        JLabel empId = new JLabel("Employee Id");
        empId.setBounds(50,400,150,30);
        empId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(empId);

        tEmpId = new JLabel();
        tEmpId.setBounds(200,400,150,30);
        tEmpId.setBackground(new Color(177,252,197));
        tEmpId.setForeground(Color.RED);
        tEmpId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(tEmpId);

        try {
            Conn c = new Conn();
            String query = "select * from employee where empId = '"+number+"'";
            ResultSet r = c.statement.executeQuery(query);
            while (r.next()){
                tname.setText(r.getString("name"));
                tfName.setText(r.getString("fName"));
                tdop.setText(r.getString("dop"));
                tSalary.setText(r.getString("salary"));
                tAddress.setText(r.getString("address"));
                tPhone.setText(r.getString("phone"));
                tEmail.setText(r.getString("email"));
                tEducation.setText(r.getString("education"));
                tAdhar.setText(r.getString("adhar"));
                tPost.setText(r.getString("post"));
                tEmpId.setText(r.getString("empId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        add = new JButton("Update");
        add.setBounds(450,550,150,30);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        back = new JButton("Back");
        back.setBounds(250,550,150,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.white);
        back.addActionListener(this);
        add(back);

        setSize(900,700);
        setLocation(300,50);
        setTitle("Add Employee Panel");
        setLayout(null);
        setResizable(false);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add){
            String fName = tfName.getText();
            String salary = tSalary.getText();
            String address = tAddress.getText();
            String phone = tPhone.getText();
            String email = tEmail.getText();
            String education = tEducation.getText();
            String post = tPhone.getText();

            try {
                Conn conn = new Conn();
                String query = "update employee set fName = '"+fName+"',salary ='"+salary+"',address = '"+address+"',phone = '"+phone+"',email = '"+email+"',education = '"+education+"',post = '"+post+"' where empId = '"+number+"'";
                conn.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Details Update Successfully");
                setVisible(false);
                new ViewEmployee();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }else {
            setVisible(false);
            new Home();
            JOptionPane.showMessageDialog(null,"Update is not possible right now");
        }
    }

    public static void main(String[] args) {
        new UpdateEmployee("");
    }
}
