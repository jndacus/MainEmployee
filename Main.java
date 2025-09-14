package com.example.hr;

public class Main {
public static void main(String[] args) {
// Employee demo
Employee e1 = new Employee();
e1.setFirstName("Jasmine");
e1.setLastName("Dacus");
e1.setEmployeeID(87654);
e1.setSalary(55000.00);
e1.employeeSummary();


System.out.println();


// Manager demo
Manager m1 = new Manager();
m1.setFirstName("Derek");
m1.setLastName("Smith");
m1.setEmployeeID(2345);
m1.setSalary(85000.00);
m1.setDepartment("Robotics");
m1.employeeSummary();
}
}
