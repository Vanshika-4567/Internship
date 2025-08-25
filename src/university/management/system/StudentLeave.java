package university.management.system;

import com.toedter.calendar.JDateChooser;

import javax.sql.rowset.JdbcRowSet;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class StudentLeave extends JFrame implements ActionListener {
    Choice choiceRoll,chTime;
    JDateChooser selDate;
    JButton submit,cancel;

    StudentLeave(){
        getContentPane().setBackground(new Color(201,232,252));
        JLabel heading=new JLabel("Apply Leave(Student)");
        heading.setFont(new Font("Tahoma",Font.BOLD,20));
        heading.setBounds(130,30,300,30);
        add(heading);


        JLabel RollNoSE=new JLabel("Search by Roll Number");
        RollNoSE.setBounds(60,100,200,20);
        RollNoSE.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(RollNoSE);

        choiceRoll=new Choice();
        choiceRoll.setBounds(60,130,200,20);
        add(choiceRoll);

        try{
            Connection1 c=new Connection1();
            ResultSet resultSet=c.statement.executeQuery("select * from student");
            while(resultSet.next()){
                choiceRoll.add(resultSet.getString("rollno"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel d1=new JLabel("Date");
        d1.setBounds(60,180,200,20);
        d1.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(d1);


        selDate=new JDateChooser();
        selDate.setBounds(60,210,200,25);
        add(selDate);


        JLabel time=new JLabel("Time Duration");
        time.setBounds(60,260,200,20);
        time.setFont(new Font("Tahoma",Font.PLAIN,18));
        add(time);

        chTime=new Choice();
        chTime.setBounds(60,290,200,20);
        chTime.add("Full Day");
        chTime.add("Half Day");
        add(chTime);

        submit=new JButton("Submit");
        submit.setBounds(60,350,100,25);
        submit.setBackground(Color.GRAY);
        submit.setForeground(Color.BLACK);
        submit.addActionListener(this);
        add(submit);


        cancel=new JButton("Cancel");
        cancel.setBounds(200,350,100,25);
        cancel.setBackground(Color.GRAY);
        cancel.setForeground(Color.BLACK);
        cancel.addActionListener(this);
        add(cancel);

        setSize(500,550);
        setLocation(550,100);
        setLayout(null);
        setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==submit){
            String rollno=choiceRoll.getSelectedItem();
            String date=((JTextField) selDate.getDateEditor().getUiComponent()).getText();
            String time=chTime.getSelectedItem();

            String Q="insert into studentLeave values('"+rollno+"','"+date+"', '"+time+"')";
            try{
                Connection1 c=new Connection1();
                c.statement.executeUpdate(Q);
                JOptionPane.showMessageDialog(null,"Leave Confirmed");
                setVisible(false);
            }catch(Exception E){
                E.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new StudentLeave();
    }
}
