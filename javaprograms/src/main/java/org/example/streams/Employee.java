package org.example.streams;

public class Employee{
    int id;
    String name;
    String department;
    double salary;
    String city;

    public Employee(int id,String name,String department,double salary,String city){
        this.id=id;
        this.name=name;
        this.department=department;
        this.salary=salary;
        this.city=city;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public String getCity() {
        return city;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + department + " " + salary + " " + city;
    }
}
