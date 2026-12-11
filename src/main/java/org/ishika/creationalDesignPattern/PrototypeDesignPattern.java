package org.ishika.creationalDesignPattern;


//The Prototype Pattern is used when we want to create a new
//object by copying an existing object instead of creating one from scratch.


class Student implements Cloneable {
  String name;
  int age;
  String course;

  Student(String name, int age, String course) {
    this.name = name;
    this.age = age;
    this.course = course;
  }

  @Override
  public Student clone(){
    try{
      return (Student)super.clone();
    }catch(CloneNotSupportedException e){
      throw new RuntimeException(e);
    }
  }

  void display() {
    System.out.println(name + " " + age + " " + course);
  }

}


public class PrototypeDesignPattern {

  public static void main(String[] args) {
    Student s1 = new Student("Ishika", 23, "CSE");
    Student s2 = s1.clone();
    s1.display();
    s2.display();

    System.out.println(s1 == s2);
  }
}
