public class LinkedList {

    // Creating the head of the linked list which is the first Node of the linkedlist
    Node head;

    //This is the Constructor for the linkedlist
    public LinkedList() {
        //Initially, the list is empty
        this.head = null;  //
    }

    // Add a new student Method  at the end of the list
    public void addStudent(int studentNumber, String firstName, String lastName) {
        // we actually create a reference of the head to check accross the linkedlist starting from the first
        Node current=head;
        while(current !=null) {
            Student existing= current.student;
            if(existing.number==studentNumber && existing.surname.equalsIgnoreCase(firstName)
                    && existing.othername.equalsIgnoreCase(lastName)) {
                System.out.println("Student already exists");
            }
            current=current.next;
        }
// now if no duplicates found, Add the student
        Student student = new Student(studentNumber, firstName, lastName);
        Node newNode = new Node(student);

        // If the list is empty, newNode becomes the head
        if (head == null) {
            head = newNode;
        } else {

            //Create a temporary node name temp, so that we don't lose the Actual value
            Node temp = head;
            // Pass through the list until the end where temp=null
            while (temp.next != null) {
                temp = temp.next;
            }
                temp.next = newNode;  // Link the last node to the new node
        }
    }

    /***********************************************************************************/


    // Delete a student by student number
    public void deleteStudent(int studentNumber) {
        if (head == null) {
            System.out.println("The list is empty.");
            return;
        }

        // If the student to delete is the head
        if (head.student.number == studentNumber) {
            head = head.next;
            return;
        }

        Node temp = head;
        // Traverse to find the student
        while (temp.next != null && temp.next.student.number != studentNumber) {
            temp = temp.next;
        }

        // If student not found
        if (temp.next == null) {
            System.out.println("Student not found.");
        } else {
            // Delete the student by bypassing the node and the java will remove it
            temp.next = temp.next.next;
        }
    }


    // Display the list of students
    public void displayStudents() {
        if (head == null) {
            System.out.println("No students in the list.");
            return;
        }

        Node temp = head;
        while (temp != null) {
            System.out.println(temp.student);  // Prints the student
            temp = temp.next;  // Move to the next node
        }
    }

    //To update the student name
    public void updateStudentName(int studentNumber, String newFirstName, String newLastName) {
        Node temp = head;

        while (temp != null) {
            if (temp.student.number == studentNumber) {
                temp.student.surname = newFirstName;
                temp.student.othername = newLastName;
                System.out.println("Student updated successfully.");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Student not found.");
    }

// for searching and Displaying the Students
    public void searchStudent(int studentNumber) {
        Node temp = head;

        while (temp != null) {
            if (temp.student.number == studentNumber) {
                System.out.println("Student found: " + temp.student);
                return;
            }
            temp = temp.next;
        }

        System.out.println("Student not found.");
    }

    //sort and display by number
    public void sortByStudentNumber() {
        if (head == null || head.next == null) return;

        boolean swapped;
        do {
            swapped = false;
            Node current = head;

            while (current.next != null) {
                if (current.student.number > current.next.student.number) {
                    // Swap student objects
                    Student temp = current.student;
                    current.student = current.next.student;
                    current.next.student = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }


}
