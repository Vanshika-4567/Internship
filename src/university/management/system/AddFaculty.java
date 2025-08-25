package university.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Queue;
import java.util.Random;

public class AddFaculty extends JFrame implements ActionListener {
    JTextField textName, textfather, textAdd, textPh, textEmail;
    JTextField textM10, textM12, textAdhar;
    JLabel empText;
    JDateChooser date;
    JComboBox c, Dp;
    JButton submit, cancel;

    Random r = new Random();
    long f4 = Math.abs((r.nextLong() % 9000L) + 1000L);

    AddFaculty() {
        getContentPane().setBackground(new Color(166, 164, 252));

        JLabel heading = new JLabel("New Teacher Details");
        heading.setBounds(310, 30, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 30));
        add(heading);

        JLabel name = new JLabel("Name");
        name.setBounds(50, 150, 100, 30);
        name.setFont(new Font("serif", Font.BOLD, 20));
        add(name);

        textName = new JTextField();
        textName.setBounds(200, 150, 150, 30);
        add(textName);


        JLabel fname = new JLabel("Father's Name");
        fname.setBounds(400, 150, 150, 30);
        fname.setFont(new Font("serif", Font.BOLD, 20));
        add(fname);

        textfather = new JTextField();
        textfather.setBounds(600, 150, 200, 30);
        add(textfather);


        JLabel empId = new JLabel("Employee Id");
        empId.setBounds(50, 200, 100, 30);
        empId.setFont(new Font("serif", Font.BOLD, 20));
        add(empId);


        JLabel DOB = new JLabel("Date of Birth");
        DOB.setBounds(400, 200, 200, 30);
        DOB.setFont(new Font("serif", Font.BOLD, 20));
        add(DOB);

        empText = new JLabel(" " + f4);
        empText.setBounds(200, 200, 150, 30);
        empText.setFont(new Font("serif", Font.BOLD, 20));
        add(empText);

        date = new JDateChooser();
        date.setBounds(600, 200, 150, 30);
        add(date);


        JLabel address = new JLabel("Address");
        address.setBounds(50, 250, 200, 30);
        address.setFont(new Font("serif", Font.BOLD, 20));
        add(address);


        textAdd = new JTextField();
        textAdd.setBounds(200, 250, 150, 30);
        add(textAdd);


        JLabel phone = new JLabel("Phone");
        phone.setBounds(400, 250, 200, 30);
        phone.setFont(new Font("serif", Font.BOLD, 20));
        add(phone);


        textPh = new JTextField();
        textPh.setBounds(600, 250, 150, 30);
        add(textPh);

        JLabel email = new JLabel("Email");
        email.setBounds(50, 300, 200, 30);
        email.setFont(new Font("serif", Font.BOLD, 20));
        add(email);


        textEmail = new JTextField();
        textEmail.setBounds(200, 300, 150, 30);
        add(textEmail);


        JLabel M10 = new JLabel("Class X (%)");
        M10.setBounds(400, 300, 200, 30);
        M10.setFont(new Font("serif", Font.BOLD, 20));
        add(M10);


        textM10 = new JTextField();
        textM10.setBounds(600, 300, 150, 30);
        add(textM10);


        JLabel M12 = new JLabel("Class XII (%)");
        M12.setBounds(50, 350, 200, 30);
        M12.setFont(new Font("serif", Font.BOLD, 20));
        add(M12);


        textM12 = new JTextField();
        textM12.setBounds(200, 350, 150, 30);
        add(textM12);


        JLabel adhar = new JLabel("Aadhar Number");
        adhar.setBounds(400, 350, 200, 30);
        adhar.setFont(new Font("serif", Font.BOLD, 20));
        add(adhar);


        textAdhar = new JTextField();
        textAdhar.setBounds(600, 350, 150, 30);
        add(textAdhar);


        JLabel Q = new JLabel("Qualification");
        Q.setBounds(50, 400, 200, 30);
        Q.setFont(new Font("serif", Font.BOLD, 20));
        add(Q);


        String course[] = {"B.Tech", "BA", "Bcom", "BCA", "BBA", "Bsc.", "MCA", "MBA", "Msc.", "Mcom.", "MA"};
        c = new JComboBox(course);
        c.setBounds(200, 400, 150, 30);
        c.setBackground(Color.WHITE);
        add(c);


        JLabel D = new JLabel("Department");
        D.setBounds(400, 400, 200, 30);
        D.setFont(new Font("serif", Font.BOLD, 20));
        add(D);


        String Depart[] = {"Computer Science", "Electronics", "Business Department", "IT"};
        Dp = new JComboBox(Depart);
        Dp.setBounds(600, 400, 150, 30);
        Dp.setBackground(Color.WHITE);
        add(Dp);


        submit = new JButton("Submit");
        submit.setBounds(250, 550, 120, 30);
        submit.setBackground(Color.gray);
        submit.setForeground(Color.BLACK);
        submit.addActionListener(this);
        add(submit);


        cancel = new JButton("Cancel");
        cancel.setBounds(450, 550, 120, 30);
        cancel.setBackground(Color.gray);
        cancel.setForeground(Color.BLACK);
        cancel.addActionListener(this);
        add(cancel);


        setSize(900, 700);
        setLocation(350, 50);
        setLayout(null);
        setVisible(true);

    }

    public static void main(String[] args) {
        new AddFaculty();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==submit){
            String name=textName.getText();
            String fname=textfather.getText();
            String empid=empText.getText();
            String dob=((JTextField) date.getDateEditor().getUiComponent()).getText();
            String address=textAdd.getText();
            String phone=textPh.getText();
            String email=textEmail.getText();
            String x=textM10.getText();
            String xii=textM12.getText();
            String adhar=textAdhar.getText();
            String course=(String) c.getSelectedItem();
            String department=(String) Dp.getSelectedItem();;

            try{
                String q="insert into teacher values('"+name+"', '"+fname+"' , '"+empid+"', '"+dob+"', '"+address+"', '"+phone+"' , '"+email+"' , '"+x+"', '"+xii+"', '"+adhar+"', '"+course+"', '"+department+"' )";
                Connection1 c1=new Connection1();
                c1.statement.executeUpdate(q);
                JOptionPane.showMessageDialog(null,"Details Inserted");
                setVisible(false);
            }catch (Exception E){
                E.printStackTrace();
            }

        }else{
            setVisible(false);
        }
    }
}