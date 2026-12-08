package com.strings.task_08_12_2026;
/*
 * 
 * *JAVA*
1.Find the second-highest number from a list.
 Find the second-lowest number from a list.
input=[5,7,3,8,2]
output:second highest-7
              second-lowest-3 
2.Find the frequency of each character in a string.
Input: "aabbccc"
Expected: a=2, b=2, c=3
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SecondHighLow {
	public static void main(String[] args) {

		List<Integer> l1 = Arrays.asList(5, 7, 3, 8, 2);
		List<Integer> sorted = new ArrayList<>(l1);

		Collections.sort(sorted);

		System.out.println("Second Highest : " + sorted.get(sorted.size() - 2));
		System.out.println("Second Lowest : " + sorted.get(1));

	}
}
