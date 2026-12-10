package com.java8.task_02_12_2026;

/*
 * *Today's Assignment* 

*Java*-

1.Square of number- Given a list of numbers, 
print the square of each number using lambda expressions.

*Javascript* :

1.Create an array of 5 employee objects.
Each employee should have:
id, name, salary, department
Requirements:
Print all employee names.
Find employees whose salary is greater than 30,000.
Find the employee with the highest salary.
Display employees from the Java department.
Calculate the total salary of all employees.
 */

import java.util.Arrays;
import java.util.List;

public class SquareOfNumber {
	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

		numbers.forEach(n -> System.out.println(n * n));
	}
}