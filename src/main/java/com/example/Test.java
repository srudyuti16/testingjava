package com.example;

public class Test {
    static void main() {
        IO.println("we are using java version ..."+System.getProperty("java.version"));

        Student s1=new Student();
        Student s2=new Student();
        s1.setRoll(10);
        s1.setName("John");
        s1.setAddress("123 Main St.");
        s2.setRoll(20);
        s2.setName("Amitava");
        s2.setAddress("Chennai");
        IO.println("details is  "+s1.getRoll()+" "+s1.getName()+" "+s1.getAddress()+" "+
                s2.getRoll()+" "+s2.getName()+" "+s2.getAddress());

    }
}
