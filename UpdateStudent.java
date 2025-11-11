import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UpdateStudent implements ActionListener {
    JFrame frame = new JFrame();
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

    //Constructor for update students
    UpdateStudent(){

        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY);

        // To add Label Number and the Textfield for the User to put a data
        label1 = new JLabel("Enter Student Number : ");
        label1.setBounds(10, 10, 150, 20);
        textField1 = new JTextField();
        textField1.setBounds(190, 10, 150, 20);
        panel.add(label1);
        panel.add(textField1);

        //add for Surname now
        label2 = new JLabel("Update Surname : ");
        label2.setBounds(10, 50, 160, 20);
        textField2 = new JTextField();
        textField2.setBounds(190, 50, 150, 20);
        panel.add(label2);
        panel.add(textField2);

        //label 3 for othernames
        label3 = new JLabel("Update Othername : ");
        label3.setBounds(10, 90, 170, 20);
        textField3 = new JTextField();
        textField3.setBounds(190, 90, 150, 20);
        panel.add(label3);
        panel.add(textField3);
// Add the Button to do the Action of Updating the List
        button1 = new JButton("Update");
        button1.setBounds(75,120,100,50);
        button1.addActionListener(this);
        panel.add(button1);

        //Will Cancel if not needed to updated Student
        button2 = new JButton("Cancel");
        button2.setBounds(185,120,100,50);
        button2.addActionListener(this);
        panel.add(button2);

        //The text Area will display that it is Updated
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

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == button1) {
            textArea.setText("Student Number : "+textField1.getText()+" is Sucessfully Updated to "+
                    "\n"+"Name : "+textField2.getText()+ " "+textField3.getText() );

        }else if(e.getSource() == button2) {
            MyGUI myGUI = new MyGUI();
            frame.dispose();
        }

    }
}
