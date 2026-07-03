package employee.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class ViewEmployee extends JFrame implements ActionListener {
    Choice choiceEmp;
    JTable table;
    JButton bSearch,bPrint,bUpdate,back;

    ViewEmployee(){
        getContentPane().setBackground(new Color(225,13,122));
        JLabel search =  new JLabel("Search By Employee Id");
        search.setBounds(20,20,150,20);
        add(search);

        choiceEmp = new Choice();
        choiceEmp.setBounds(180,20,150,20);
        add(choiceEmp);

        try{
            Conn conn = new Conn();
            ResultSet resultSet = conn.statement.executeQuery("select * from employee");
            while (resultSet.next()){
                choiceEmp.add(resultSet.getString("empId"));
            }
        }catch (Exception e){
            e.printStackTrace();
        }

        table = new JTable();
        try {
            Conn c = new Conn();
            ResultSet rs = c.statement.executeQuery("select * from employee");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        }catch (Exception ex){
            ex.printStackTrace();
        }

        JScrollPane jp = new JScrollPane(table);
        jp.setBounds(0,100,900,600);
        add(jp);

        bSearch = new JButton("Search");
        bSearch.setBounds(20,70,80,20);
        bSearch.addActionListener(this);
        add(bSearch);

        bPrint = new JButton("Print");
        bPrint.setBounds(120,70,80,20);
        bPrint.addActionListener(this);
        add(bPrint);

        bUpdate = new JButton("Update");
        bUpdate.setBounds(220,70,80,20);
        bUpdate.addActionListener(this);
        add(bUpdate);

        back = new JButton("Back");
        back.setBounds(320,70,80,20);
        back.addActionListener(this);
        add(back);

        setSize(900,700);
        setLocation(300,100);
        setTitle("View Employee Panel");
        setLayout(null);
        setResizable(false);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == bSearch){
            String query = "select * from employee where empId = '"+choiceEmp.getSelectedItem()+"'";
            try {
                Conn conn = new Conn();
                ResultSet resultSet = conn.statement.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == bPrint) {
            try{
                table.print();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else if (e.getSource() == bUpdate) {
            setVisible(false);
            new UpdateEmployee(choiceEmp.getSelectedItem());
        }else {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new ViewEmployee();
    }
}
