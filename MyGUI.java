import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MyGUI  implements ActionListener {

    LinkedList studentList = new LinkedList();

    JFrame frame;
    JPanel panel;
    JTextArea textArea;
    JButton Addbutton;
    JButton Deletebutton;
    JButton Updatebutton;
    JButton SortButton; // this should sort and Display the Names
    JButton Listbutton;
    JButton Searchbutton;




    MyGUI(){
        frame = new JFrame();
        frame.setTitle("Student Management System");
        frame.setSize(350,500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);



        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.black);//Must remove afterwards
        frame.add(panel);

   //1. Make the Add new Student Button
        Addbutton = new JButton("Add");
        Addbutton.setBounds(10,10,100,50);
        Addbutton.addActionListener(this);
        panel.add(Addbutton);

        // 2.To make the Update Button Here
        Updatebutton = new JButton("Update");
        Updatebutton.setBounds(120,10,100,50);
        Updatebutton.addActionListener(this);
        panel.add(Updatebutton);

        //3.To do the Delete Button
        Deletebutton = new JButton("Delete");
        Deletebutton.setBounds(230,10,100,50);
        panel.add(Deletebutton);

        //4.To add the Sort button
        SortButton = new JButton("Sort");
        SortButton.setBounds(10,70,100,50);
        panel.add(SortButton);

        //5. to make the List Button
        Listbutton = new JButton("List");
        Listbutton.setBounds(120,70,100,50);
        panel.add(Listbutton);

        //6. To do the search Button
        Searchbutton = new JButton("Search");
        Searchbutton.setBounds(230,70,100,50);
        Searchbutton.addActionListener(this);
        panel.add(Searchbutton);



        //To add a textArea to Display the list of the Student
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setBackground(Color.LIGHT_GRAY);
        textArea.setText("Number");
        textArea.setFont(new Font("Serif", Font.BOLD, 20));
        textArea.setBounds(10,140,320,300);
        panel.add(textArea);










        frame.setVisible(true);
    }

    // Update the JTextArea in MyGUI to show the current list of students
    public void updateTextArea() {
        StringBuilder studentListText = new StringBuilder();

        // Traverse the linked list and add each student's details to the text
        Node current = studentList.head;
        while (current != null) {
            studentListText.append(current.student).append("\n");
            current = current.next;
        }

        // Update the JTextArea with the current student list
        textArea.setText(studentListText.toString());
    }

    // to add the method that it will do when click od add button
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == Addbutton){
            ADDStudent add=new ADDStudent(studentList, this);

        }
        else if(e.getSource() == Updatebutton){
            UpdateStudent update=new UpdateStudent();
            frame.dispose();
        } else if (e.getSource()==Searchbutton) {

            Search search=new Search();
            frame.dispose();
        }else if (e.getSource() == Listbutton) {
        }

    }
}

