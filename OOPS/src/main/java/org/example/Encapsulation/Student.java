package org.example.Encapsulation;
//Encapsulation is keeping data private and providing controlled access through methods.
public class Student {
    private int age;
    private String name;


    public int getAge(){
        return age;
    }

    public String getName(){
        return name;
    }

    public void setAge(int age){
        this.age=age;
    }

    public void setName(String name){
        this.name=name;
    }



}

class Demo{
    public static void main(String[] args){
        Student student=new Student();
        student.setAge(25);
        student.setName("Pooja");
        System.out.println("My name is: "+ student.getName() +" and "+"my age is: "+student.getAge());
    }
}
