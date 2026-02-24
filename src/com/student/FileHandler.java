package com.student;

import java.io.*;
import java.util.ArrayList;

public class FileHandler {

    public static void saveData(ArrayList<Student> students) {
        try {
            ObjectOutputStream oos =
                    new ObjectOutputStream(new FileOutputStream("students.dat"));
            oos.writeObject(students);
            oos.close();
        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    public static ArrayList<Student> loadData() {
        try {
            ObjectInputStream ois =
                    new ObjectInputStream(new FileInputStream("students.dat"));
            return (ArrayList<Student>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}