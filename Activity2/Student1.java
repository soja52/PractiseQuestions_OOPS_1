// Class with constructor
class Student1 {
    int id;
    String name;

    // Constructor (same name as class, no return type)
    Student1(int i, String n) {
        id = i;
        name = n;
    }

    // Method to display values
    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
    }

    public static void main(String[] args) {
        // Creating objects using constructor
        Student1 s1 = new Student1(101, "Amit");
        Student1 s2 = new Student1(102, "Neha");

        // Displaying data
        s1.display();
        s2.display();
    }
}