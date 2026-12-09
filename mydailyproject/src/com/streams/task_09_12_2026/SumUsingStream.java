package com.streams.task_09_12_2026;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * JAVA:
1.Write a Java program to find the sum of all elements in an ArrayList using Stream API.
Input:[10,20,30,40]
Output:100

2.Write a program to find the first repeating character in a string using stream api.
Input:swiss
Output:w
 */
public class SumUsingStream {

	public static void main(String[] args) {

		List<Integer> ls = new ArrayList<>(Arrays.asList(10, 20, 30, 40));

		int sum = ls.stream().mapToInt(Integer::intValue).sum();

		System.out.println("The sum of elements : " + sum);
	}

}
