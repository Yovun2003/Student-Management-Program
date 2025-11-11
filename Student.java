public class Student {

    int number;
    String surname;
    String othername;

    //Constructor for the Student Class
     Student(int number, String surname, String othername) {
        this.number = number;
        this.surname = surname;
        this.othername = othername;
    }

    //Method to get the full name
    public String getFullName() {
        return surname + ", " + othername;
    }

    //Method to format the input into String
    @Override
    public String toString() {
        return "Number: " + number + "- Name: " + getFullName();
    }


}
