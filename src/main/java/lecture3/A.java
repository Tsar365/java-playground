package main.java.lecture3;

public class A {

    String name;
    int age;

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        A obj = new A();

        obj.name = "Hello";
        obj.age = 22;

        obj.displayInfo();
    }
}