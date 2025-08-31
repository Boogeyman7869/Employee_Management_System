package EmployeeManagement;

import java.util.*;

//Generic method to print any collection
public class Utils {
	public static <T> void printCollection(Collection<T> collection) {
		for(T item : collection) {
			System.out.println(item);
		}
	}
	
	
	// Generic bounded method to calculate total salary
	public static <T extends Number> double calculateTotalSalary(List<T> salaries) {
		double total = 0;
		for(T s: salaries) {
			total += s.doubleValue();
		}
		return total;
	}
	
	//Wildcard Member
	public static void displayEmployees(List<? extends Employee<?>> employees) {
		for (Employee<?> emp : employees) {
			System.out.println(emp);
		}
	}

}
