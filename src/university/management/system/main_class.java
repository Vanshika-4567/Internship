package university.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class main_class extends JFrame implements ActionListener {
    main_class(){
        ImageIcon i1=new ImageIcon("backend.jpg");
        JLabel img=new JLabel(i1);
        img.setBounds(0,0,1540,850);
        add(img);

        JMenuBar mb=new JMenuBar();
        //new information

        JMenu newInfo=new JMenu("New Information");
        newInfo.setBackground(Color.BLACK);
        mb.add(newInfo);

        JMenuItem facultyInfo=new JMenuItem("New Faculty Information");
        facultyInfo.setBackground(Color.WHITE);
        facultyInfo.addActionListener(this);
        newInfo.add(facultyInfo);

        JMenuItem studentInfo=new JMenuItem("New Student Information");
        studentInfo.setBackground(Color.WHITE);
        studentInfo.addActionListener(this);
        newInfo.add(studentInfo);

        // Details

        JMenu details=new JMenu("New Details");
        details.setBackground(Color.BLACK);
        mb.add(details);

        JMenuItem facultyDetails=new JMenuItem("View Faculty Details");
        facultyDetails.setBackground(Color.WHITE);
        facultyDetails.addActionListener(this);
        details.add(facultyDetails);

        JMenuItem studentDetails=new JMenuItem("View Student Details");
        studentDetails.setBackground(Color.WHITE);
        studentDetails.addActionListener(this);
        details.add(studentDetails);

        //leave

        JMenu leave=new JMenu("Apply Leave");
        leave.setBackground(Color.BLACK);
        mb.add(leave);

        JMenuItem facultyLeave=new JMenuItem("Faculty Leave");
        facultyLeave.setBackground(Color.WHITE);
        facultyLeave.addActionListener(this);
        leave.add(facultyLeave);

        JMenuItem studentLeave=new JMenuItem("Student Leave");
        studentLeave.setBackground(Color.WHITE);
        studentLeave.addActionListener(this);
        leave.add(studentLeave);

        //leave Details

        JMenu leaveDetails=new JMenu("Leave Details");
        leaveDetails.setBackground(Color.BLACK);
        mb.add(leaveDetails);

        JMenuItem facultyLeaveDetails=new JMenuItem("Faculty Leave Details");
        facultyLeaveDetails.setBackground(Color.WHITE);
        facultyLeaveDetails.addActionListener(this);
        leaveDetails.add(facultyLeaveDetails);

        JMenuItem studentLeaveDetails=new JMenuItem("Student Leave Details");
        studentLeaveDetails.setBackground(Color.WHITE);
        studentLeaveDetails.addActionListener(this);
        leaveDetails.add(studentLeaveDetails);

        //exam

        JMenu exam=new JMenu("Examination");
        exam.setBackground(Color.BLACK);
        mb.add(exam);

        JMenuItem ExaminationDetails=new JMenuItem("Examination Result");
        ExaminationDetails.setBackground(Color.WHITE);
        ExaminationDetails.addActionListener(this);
        exam.add(ExaminationDetails);

        JMenuItem EnterMarks=new JMenuItem("Enter Marks");
        EnterMarks.setBackground(Color.WHITE);
        EnterMarks.addActionListener(this);
        exam.add(EnterMarks);

        // update info

        JMenu updateInfo=new JMenu("Update Details");
        updateInfo.setBackground(Color.BLACK);
        mb.add(updateInfo);

        JMenuItem updateFacultyInfo=new JMenuItem("Update Faculty Details");
        updateFacultyInfo.setBackground(Color.WHITE);
        updateFacultyInfo.addActionListener(this);
        updateInfo.add(updateFacultyInfo);

        JMenuItem updateStudentInfo=new JMenuItem("Update Student Details");
        updateStudentInfo.setBackground(Color.WHITE);
        updateStudentInfo.addActionListener(this);
        updateInfo.add(updateStudentInfo);

        //fee

        JMenu fee=new JMenu("Fee Details");
        fee.setBackground(Color.BLACK);
        fee.addActionListener(this);
        mb.add(fee);

        JMenuItem feeStructure=new JMenuItem("Fee Structure");
        feeStructure.setBackground(Color.WHITE);
        feeStructure.addActionListener(this);
        fee.add(feeStructure);

        JMenuItem feeForm=new JMenuItem("Student Fee Form");
        feeForm.setBackground(Color.WHITE);
        feeForm.addActionListener(this);
        fee.add(feeForm);

        //utility

        JMenu utility=new JMenu("Utility");
        utility.setBackground(Color.BLACK);
        mb.add(utility);

        JMenuItem calculator=new JMenuItem("Calculator");
        calculator.setBackground(Color.WHITE);
        calculator.addActionListener(this);
        utility.add(calculator);

        JMenuItem notepad=new JMenuItem("Notepad");
        notepad.setBackground(Color.WHITE);
        notepad.addActionListener(this);
        utility.add(notepad);

        //about

        JMenu about=new JMenu("About");
        about.setBackground(Color.BLACK);

        mb.add(about);

        JMenuItem About=new JMenuItem("About");
        About.setBackground(Color.WHITE);
        About.addActionListener(this);
        about.add(About);

        //exit

        JMenu exit=new JMenu("Exit");
        exit.setBackground(Color.BLACK);
        mb.add(exit);

        JMenuItem Exit=new JMenuItem("Exit");
        Exit.setBackground(Color.WHITE);
        Exit.addActionListener(this);
        exit.add(Exit);

        setJMenuBar(mb);
        setSize(1540,850);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String sm=e.getActionCommand();
        if(sm.equals("Exit")){
            System.exit(15);
        } else if (sm.equals("Calculator")) {
            try{
                Runtime.getRuntime().exec("calc.exe");
            }catch (Exception E){
                E.printStackTrace();
            }
        }else if(sm.equals("Notepad")){
            try{
                Runtime.getRuntime().exec("notepad.exe");
            }catch(Exception E){
                E.printStackTrace();
            }

        }else if(sm.equals("New Faculty Information")){
            new AddFaculty();
        } else if (sm.equals("New Student Information")) {
            new AddStudent();
        }else if(sm.equals("View Faculty Details")){
            new TeacherDetails();
        }else if(sm.equals("View Student Details")){
            new StudentDetails();
        }else if(sm.equals("Faculty Leave")){
            new TeacherLeave();
        }else if(sm.equals("Student Leave")){
            new StudentLeave();
        }else if(sm.equals("Faculty Leave Details")){
            new TeacherLeaveDetails();
        }else if(sm.equals("Student Leave Details")){
            new StudentLeaveDetails();
        }else if(sm.equals("Update Faculty Details")) {
            new UpdateTeacher();
        }else if(sm.equals("Update Student Details")){
            new UpdateStudent();
        }else if(sm.equals("Enter Marks")){
            new EnterMarks();
        } else if (sm.equals("Examination Result")) {
            new ExaminationDetails();
        }else if(sm.equals("About")){
            new About(); // This will open your About window/dialog
        }
    }

    public static void main(String[] args) {
        new main_class();
    }


}
