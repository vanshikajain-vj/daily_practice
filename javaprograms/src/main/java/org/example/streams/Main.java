package org.example.streams;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    static void main() {
        List<Employee> employees= List.of(
                new Employee(1,"Vanshika","IT",60000,"Delhi"),
                new Employee(2,"Suthi","HR",50000,"Mumbai"),
                new Employee(3,"Shradha","IT",70000,"Bangalore"),
                new Employee(4,"Keshav","Finance",55000,"Delhi"),
                new Employee(5,"Vikram","HR",45000,"Mumbai")
        );

        //stream operations
        //41.sort employees by salary
        List<Employee> sortedBySal= employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .toList();
        System.out.println(sortedBySal);

        //42.group employees by department
        Map<String,List<Employee>> groupByDept= employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(groupByDept);

        //43.find employees with sal>50000
        List<Employee> salGreaterThan50K = employees.stream()
                .filter(e->e.getSalary()>50000)
                .toList();
        System.out.println(salGreaterThan50K);

        //44.group by dept+count
        Map<String,Long> countByDept= employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
        System.out.println(countByDept);

        //45.group by department+highest salary
        Map<String, Employee> highestSalByDept = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(Comparator.comparing(Employee::getSalary)),
                                opt -> opt.orElse(null)
                        )
                ));
        System.out.println(highestSalByDept);

        //46.group by dept+average sal
        Map<String,Double> avgSalByDept= employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(avgSalByDept);

        //47.group employees by city
        Map<String,List<Employee>> groupByCity= employees.stream()
                .collect(Collectors.groupingBy(Employee::getCity));
        System.out.println(groupByCity);

        //48.find employee with highest sal
        Employee highestSal= employees.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .orElse(null);
        System.out.println(highestSal);

        //49.find employee with lowest sal
        Employee lowestSal= employees.stream()
                .min(Comparator.comparing(Employee::getSalary))
                .get();
        System.out.println(lowestSal);

        //50.find average salary of all employees
        double avgSal= employees.stream()
                .collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println(avgSal);

        //51.find second highest salary employee
        Employee secondHighestSal= employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .skip(1)
                .findFirst()
                .get();
        System.out.println(secondHighestSal);

    }
}
