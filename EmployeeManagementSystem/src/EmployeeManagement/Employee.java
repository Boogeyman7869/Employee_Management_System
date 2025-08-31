package EmployeeManagement;

import java.util.Objects;


    //Generic Class
    public class Employee<T> {
	private int id;
	private String name;
	private T department;
	private double salary;
	
	public Employee(int id, String name, T department, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}
	
	//Getters for fields

	public int getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public T getDepartment() {
		return department;
	}

	public double getSalary() {
		return salary;
	}
	
	//Setters for fields

	public void setId(int id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setDepartment(T department) {
		this.department = department;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	
	@Override
	public String toString() {
		return "Employee{id=" + id + ", name=" + name + ",department=" + department + ",salary=" + salary + "}";
	}
	
	@Override
	public boolean equals(Object o) {
		if(this == o) return true;
		if(!(o instanceof Employee<?> emp))return false;
		return id == emp.id;
	}
	
	@Override
	public int hashCode(){
		return Objects.hash(id);
	}

}
