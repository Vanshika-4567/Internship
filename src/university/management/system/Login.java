package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JTextField t1;
    JPasswordField p1;
    JButton login,back;
    Login(){
        JLabel l1=new JLabel("Username");
        l1.setBounds(40,20,100,20);
        l1.setForeground(Color.BLACK);
        add(l1);

        t1=new JTextField();
        t1.setBounds(150,20,150,20);
        add(t1);

        JLabel labelPass=new JLabel("Password");
        labelPass.setBounds(40,70,150,20);
        labelPass.setForeground(Color.BLACK);
        add(labelPass);

        p1=new JPasswordField();
        p1.setBounds(150,70,150,20);
        add(p1);

        login=new JButton("Login");
        login.setBounds(40,140,120,30);
        login.setBackground(Color.gray);
        login.setForeground(Color.BLACK);
        login.addActionListener(this);
        add(login);

        back=new JButton("Back");
        back.setBounds(180,140,120,30);
        back.setBackground(Color.gray);
        back.setForeground(Color.BLACK);
        back.addActionListener(this);
        add(back);

        ImageIcon i1=new ImageIcon("loginGirl.jpeg");
        JLabel img=new JLabel(i1);
        img.setBounds(350,20,200,200);
        add(img);

        ImageIcon i2=new ImageIcon("loginbacknew.jpg");
        JLabel image=new JLabel(i2);
        image.setBounds(0,0,600,300);
        add(image);

        setSize(600,300);
        setLocation(500,250);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==login){
            String username=t1.getText();
            String password=p1.getText();

            String query="select * from login where username='"+username+"' and password='"+password+"'";

            try{
                Connection1 c=new Connection1();
                ResultSet resultSet=c.statement.executeQuery(query);

                if(resultSet.next()){
                    setVisible(false);
                    new main_class();
                }else{
                    JOptionPane.showMessageDialog(null,"Invalid username or password");
                }
            }catch(Exception E){
                System.out.println(E.getMessage());
            }
        }else{
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}
