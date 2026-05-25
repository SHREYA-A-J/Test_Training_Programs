package com.training.serialization; 
 
import java.io.Serializable; 
 
// Serializable means this object can be saved into a file 
public class Student implements Serializable { 
 
    // Good practice (version id for serialized class) 
    private static final long serialVersionUID = 1L; 
 
    private int id; 
    private String name; 
    private double marks; 
 
    // Constructor 
    public Student(int id, String name, double marks) { 
        this.id = id; 
        this.name = name; 
        this.marks = marks; 
    } 
 
    // toString() prints object values nicely in console 
    @Override 
    public String toString() { 
        return "Student{id=" + id + ", name='" + name + "', marks=" + marks + "}"; 
    } 
} 