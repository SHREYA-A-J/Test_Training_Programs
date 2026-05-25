package demo;

public class Main {
    public static void main(String[] args) {
        // Create object of Pojo class
        Pojo s = new Pojo();

        // Set values using setters
        s.setName("Varshith");
        s.setRollNumber(21);
        s.setCourse("Computer Science");
        s.setMarks(450);
        s.setCgpa(8.7);
        s.setBloodGroup("B+");

        // Print all values using getters
        System.out.println("Name: " + s.getName());
        System.out.println("Roll Number: " + s.getRollNumber());
        System.out.println("Course: " + s.getCourse());
        System.out.println("Marks: " + s.getMarks());
        System.out.println("CGPA: " + s.getCgpa());
        System.out.println("Blood Group: " + s.getBloodGroup());
    }
}
