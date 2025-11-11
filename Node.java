public class Node {

    Student student;  // The student data
    Node next;
    //Adding the data to the node
    public Node(Student student) {
        this.student = student;
        this.next = null;  // Initially, next is null
    }
}

