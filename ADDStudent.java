import org.w3c.dom.ls.LSOutput;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ADDStudent implements ActionListener {

    LinkedList studentList;
    MyGUI mainGUI;
    JFrame frame;
    JLabel label1;
    JLabel label2;
    JLabel label3;
    JTextField textField1;
    JTextField textField2;
    JTextField textField3;
    JTextArea textArea;
    JPanel panel;
    JButton button1;
    JButton button2;


    ADDStudent(LinkedList studentList, MyGUI mainGUI) {
        this.studentList = studentList;
        this.mainGUI = mainGUI;


        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY);

        // To add Label Number and the Textfield for him to put a textfield
        label1 = new JLabel("Enter Student Number : ");
        label1.setBounds(10, 10, 150, 20);
        textField1 = new JTextField();
        textField1.setBounds(190, 10, 150, 20);
        panel.add(label1);
        panel.add(textField1);

        //add for Surname now
        label2 = new JLabel("Enter Student Surname : ");
        label2.setBounds(10, 50, 160, 20);
        textField2 = new JTextField();
        textField2.setBounds(190, 50, 150, 20);
        panel.add(label2);
        panel.add(textField2);

        //label 3 for othernames
        label3 = new JLabel("Enter Student Othername : ");
        label3.setBounds(10, 90, 170, 20);
        textField3 = new JTextField();
        textField3.setBounds(190, 90, 150, 20);
        panel.add(label3);
        panel.add(textField3);

        button1 = new JButton("Add Student");
        button1.setBounds(75,120,100,50);
        button1.addActionListener(this);
        panel.add(button1);

        button2 = new JButton("Cancel");
        button2.setBounds(185,120,100,50);
        button2.addActionListener(this);
        panel.add(button2);

            textArea = new JTextArea();
            textArea.setEditable(false);
            textArea.setBounds(10,190,330,70);
            textArea.setBackground(Color.BLACK);
            textArea.setForeground(Color.WHITE);
            textArea.setFont(new Font("Times New Roman", Font.PLAIN, 15));
            panel.add(textArea);



        frame = new JFrame();
        frame.setTitle("Add Student");
        frame.setSize(350, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(panel);
        frame.setVisible(true);



    }
    // implement the action the button will do when click
    @Override
    public void actionPerformed(ActionEvent e) {
      if(e.getSource() == button1) {
          // Get data from text fields
          int studentNumber = Integer.parseInt(textField1.getText());
          String firstName = textField2.getText();
          String lastName = textField3.getText();

          // Add student to the linked list
          studentList.addStudent(studentNumber, firstName, lastName);

          // Update the JTextArea in MyGUI to reflect the new list
          mainGUI.updateTextArea();


          // Display confirmation in the text area
          textArea.setText("Student Number: " + studentNumber + "\nName: " + firstName + " " + lastName + "\nSuccessfully Added");


      }else if(e.getSource() == button2) {
          MyGUI myGUI = new MyGUI();
          frame.dispose();
      }

    }
}

