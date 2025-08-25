package university.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class TeacherLeaveDetails extends JFrame implements ActionListener {
    Choice empChoice;
    JTable table;
    JButton search,cancel,print;

    TeacherLeaveDetails(){
        getContentPane().setBackground(new Color(201,232,252));

        JLabel heading=new JLabel("Search by Employee Id");
        heading.setBounds(20,20,150,20);
        add(heading);

        empChoice=new Choice();
        empChoice.setBounds(180,20,150,20);
        add(empChoice);

        try{
            Connection1 c=new Connection1();
            ResultSet resultSet=c.statement.executeQuery("select * from teacher");
            while(resultSet.next()){
                empChoice.add(resultSet.getString("empid"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        table=new JTable();
         try{
             Connection1 c=new Connection1();
             ResultSet resultSet=c.statement.executeQuery("select * from teacherLeave");
             table.setModel(DbUtils.resultSetToTableModel(resultSet));
         }catch(Exception e){
             e.printStackTrace();
         }

         JScrollPane sc=new JScrollPane(table);
         sc.setBounds(0,100,900,600);
         add(sc);

         search=new JButton("Search");
         search.setBounds(20,70,80,20);
         search.addActionListener(this);
         add(search);

        print=new JButton("Print");
        print.setBounds(120,70,80,20);
        print.addActionListener(this);
        add(print);

        cancel=new JButton("Cancel");
        cancel.setBounds(220,70,80,20);
        cancel.addActionListener(this);
        add(cancel);

        setSize(900,700);
        setLocation(300,100);
        setLayout(null);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==search){
            String q="select * from teacherLeave where empid='"+empChoice.getSelectedItem()+"'";
            try{
                Connection1 c=new Connection1();
                ResultSet resultSet=c.statement.executeQuery(q);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
            }catch (Exception E){
                E.printStackTrace();
            }

        }else if(e.getSource()==print){
            try{
                table.print();
            }catch (Exception E){
                E.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new TeacherLeaveDetails();
    }
}
