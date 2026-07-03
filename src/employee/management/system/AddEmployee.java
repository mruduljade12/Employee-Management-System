package employee.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class AddEmployee extends JFrame implements ActionListener{
    JTextField tname,tfName,tAddress,tPhone,tAdhar,tEmail,tSalary,tPost;
    JLabel tEmpId;
    JDateChooser tdop;
    JComboBox boxEducation;
    JButton add,back;
    Random random = new Random();
    int number = random.nextInt(999999);

    AddEmployee(){
        getContentPane().setBackground(new Color(163,255,188));

        JLabel heading = new JLabel("Add Employee Detail");
        heading.setBounds(320,30,500,50);
        heading.setFont(new Font("serif",Font.BOLD,25));
        add(heading);

        JLabel name = new JLabel("Name");
        name.setBounds(50,150,150,30);
        name.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(name);

        tname = new JTextField();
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

        tdop = new JDateChooser();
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

        String items[] = {"BBA","B.TECH","BCA","BA","BSC","B.COM","MBA","MCA","M.TECH","MSC","PHD"};
        boxEducation = new JComboBox(items);
        boxEducation.setBackground(new Color(177,252,197));
        boxEducation.setBounds(600,300,150,30);
        add(boxEducation);

        JLabel adhar = new JLabel("Adhar Number");
        adhar.setBounds(50,350,150,30);
        adhar.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(adhar);

        tAdhar = new JTextField();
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

        tEmpId = new JLabel(""+number);
        tEmpId.setBounds(200,400,150,30);
        tEmpId.setBackground(new Color(177,252,197));
        tEmpId.setForeground(Color.RED);
        tEmpId.setFont(new Font("SAN_SERIF",Font.BOLD,20));
        add(tEmpId);

        add = new JButton("Add");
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
            String name = tname.getText();
            String fName = tfName.getText();
            String dob = ((JTextField) tdop.getDateEditor().getUiComponent()).getText();
            String salary = tSalary.getText();
            String address = tAddress.getText();
            String phone = tPhone.getText();
            String email = tEmail.getText();
            String education = (String) boxEducation.getSelectedItem();
            String post = tPost.getText();
            String empId = tEmpId.getText();
            String adhar = tAdhar.getText();

            try{
                Conn conn = new Conn();
                String query = "insert into employee values('"+name+"','"+fName+"','"+dob+"','"+salary+"','"+address+"','"+phone+"','"+email+"','"+education+"','"+post+"','"+adhar+"','"+empId+"')";
                conn.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Details Added Successfully");
                setVisible(false);
                new Home();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }else {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}
