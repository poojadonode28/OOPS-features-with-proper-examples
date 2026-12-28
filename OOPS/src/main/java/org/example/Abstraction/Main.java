package org.example.Abstraction;

public class Main {
    public static void main(String[] args) {

        Animal cat = new Cat();
        cat.intro();
        Animal dog = new Dog();
        dog.intro();
    }
}
//abstrat class object will not be created
//we can create constructor for abstract class
//no requirement of public constructor we can keep them protected