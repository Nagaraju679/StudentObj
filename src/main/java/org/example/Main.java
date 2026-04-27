package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student s1 = new Student(101,"Raju",24);
        System.out.println(s1.name);

        Student s2 = new Student(102,"Mohan",40);
        System.out.println(s2.name);
    }
}