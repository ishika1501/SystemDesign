package org.ishika.BehaviouralDesignPattern;

//Instead of adding new methods to every class whenever we introduce a new operation,
// we create a separate Visitor class that performs those operations.

interface Employee {

  void accept(EmployeeVisitor emp);
}

interface EmployeeVisitor {

  void visit(Developer1 developer);
  void visit(Manager1 manager);
}

class Developer1 implements Employee {

  String name;
  int salary;

  Developer1(String name, int salary) {
    this.name = name;
    this.salary = salary;
  }

  public void accept(EmployeeVisitor visitor) {
    visitor.visit(this);
  }
}

class Manager1 implements Employee {

  String name;
  int salary;

  Manager1(String name, int salary) {
    this.name = name;
    this.salary = salary;
  }

  public void accept(EmployeeVisitor visitor) {
    visitor.visit(this);
  }
}

class SalaryVisitor implements EmployeeVisitor {

  @Override
  public void visit(Developer1 developer) {
    System.out.println(developer.name + " salary: " + developer.salary);
  }

  @Override
  public void visit(Manager1 manager) {
    System.out.println(manager.name + " salary: " + manager.salary);
  }
}

class ReportVisitor implements EmployeeVisitor {

  @Override
  public void visit(Developer1 developer) {
    System.out.println("Generating Developer report for " + developer.name);
  }

  @Override
  public void visit(Manager1 manager) {
    System.out.println("Generating Manager report for " + manager.name);
  }
}

public class VisitorDesignPattern {

  public static void main(String[] args) {
    Employee dev = new Developer1("Rahul", 80000);
    Employee manager = new Manager1("Amit", 120000);

    EmployeeVisitor salary = new SalaryVisitor();
    EmployeeVisitor report = new ReportVisitor();

    dev.accept(salary);
    manager.accept(salary);

    dev.accept(report);
    manager.accept(report);
  }
}
