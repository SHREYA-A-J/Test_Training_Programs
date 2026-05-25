package demo;

public class Student {

    // Fields
    private int rollNumber;
    private String name;
    private String course;
    private int marks;
    private double cgpa;
    private String bloodGroup;

    // Getters and Setters
    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    // Example usage
    public static void main(String[] args) {
        // Create object
        Student s = new Student();

        // Set values using setters
        s.setName("Varshith RS");
        s.setRollNumber(50);
        s.setCourse("Computer Science");
        s.setMarks(450);
        s.setCgpa(8.7);
        s.setBloodGroup("B+");

        // Print all values
        System.out.println("Name: " + s.getName());
        System.out.println("Roll Number: " + s.getRollNumber());
        System.out.println("Course: " + s.getCourse());
        System.out.println("Marks: " + s.getMarks());
        System.out.println("CGPA: " + s.getCgpa());
        System.out.println("Blood Group: " + s.getBloodGroup());
    }
}
