package university.management.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame implements Runnable{
    Thread th;

    Splash(){
        setLayout(new BorderLayout());

        ImageIcon i1=new ImageIcon("kuklogo1.jpg");
        JLabel img=new JLabel(i1);
        img.setHorizontalAlignment(JLabel.CENTER);
        img.setVerticalAlignment(JLabel.CENTER);
        img.setBounds(600,0,1000,600);
        img.setIcon(i1);
        add(img,BorderLayout.CENTER);

        th=new Thread(this);
        th.start();
        setVisible(true);

        int x=1;
        for(int i=2;i<=600;i+=4,x+=1){
            setLocation(600 - ((i + x)/2), 350 - (i/2));
            setSize(i + 3 * x, i+x/2);
            try{
                Thread.sleep(10);
            }catch(Exception e){
                e.printStackTrace();
            }
        }


    }
    public void run(){
        try{
            Thread.sleep(7000);
            setVisible(false);
            new Login(); //jese ist close hoga logn frame open ho jayega
        }catch (Exception e){
            e.printStackTrace();
        }

    }
    public static void main(String[] args) {
        new Splash();
    }

}
