package com.codegnan.constructorchainingassignment;
import java.util.Scanner;
public class Employee {

	
		    private int empId;
		    private String name;
		    private double salary;
		    private int experience;

		    // Constructor 1 (default or partial)
		    public Employee() {
		        this(0, "Not Assigned", 0.0, 0); // constructor chaining
		    }

		    // Constructor 2 (parameterized)
		    public Employee(int empId, String name, double salary, int experience) {
		        this.empId = empId;
		        this.name = name;
		        this.salary = salary;
		        this.experience = experience;
		    }

		    public double calculateBonus() {
		        if (this.experience < 3) {
		            return this.salary * 0.05;
		        } else if (this.experience <= 7) {
		            return this.salary * 0.10;
		        } else {
		            return this.salary * 0.15;
		        }
		    }

		    public void display() {
		        System.out.println("Employee Details:");
		        System.out.println("ID: " + this.empId);
		        System.out.println("Name: " + this.name);
		        System.out.println("Salary: " + this.salary);
		        System.out.println("Experience: " + this.experience);
		        System.out.println("Bonus: " + this.calculateBonus());
		    }
		

		public class TechNova {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        int empId = sc.nextInt();
		        String name = sc.next();
		        double salary = sc.nextDouble();
		        int experience = sc.nextInt();

		        Employee emp = new Employee(empId, name, salary, experience);
		        emp.display();

		        sc.close();
		    }
		}


	

}
