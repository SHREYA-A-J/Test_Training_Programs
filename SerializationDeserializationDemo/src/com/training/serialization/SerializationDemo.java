package com.training.serialization; 
 
import java.io.FileInputStream; 
import java.io.FileOutputStream; 
import java.io.ObjectInputStream; 
import java.io.ObjectOutputStream; 
 
public class SerializationDemo { 
 
    public static void main(String[] args) { 
 
        // File name where object will be stored 
        String fileName = "student.ser"; 
 
        // Create object 
        Student student1 = new Student(101, "Mohan", 92.5); 
 
        // ============================ 
        // 1) SERIALIZATION (Write object to file) 
        // ============================ 
        try { 
            FileOutputStream fos = new FileOutputStream(fileName); 
            ObjectOutputStream oos = new ObjectOutputStream(fos); 
 
            oos.writeObject(student1); // Save object into file 
 
            oos.close(); 
            fos.close(); 
 
            System.out.println("Serialization successful!"); 
            System.out.println("Saved object: " + student1); 
 
        } catch (Exception e) { 
            System.out.println("Error during serialization"); 
            e.printStackTrace(); 
        } 
 
        // ============================ 
        // 2) DESERIALIZATION (Read object from file) 
        // ============================ 
        try { 
            FileInputStream fis = new FileInputStream(fileName); 
            ObjectInputStream ois = new ObjectInputStream(fis); 
 
            Student student2 = (Student) ois.readObject(); // Read object from file 
 
            ois.close(); 
            fis.close(); 
 
            System.out.println("Deserialization successful!"); 
            System.out.println("Read object: " + student2); 
 
        } catch (Exception e) { 
            System.out.println("Error during deserialization"); 
            e.printStackTrace(); 
        } 
    } 
} 