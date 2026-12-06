package com.strings.task_23_11_2026;

/*
 * Today's Assignment 

Java
1.Expand Encoded String (like a2b17c3)
 Example: Input: "a2b17b3" → Output: "aabbbbbbbbbbbbbbbbbccc"
2.Compress Repeating Characters
 Example: Input: "aaabbbbccccc" → Output: "a3b4c5"
 */

import java.util.Scanner;

public class NumberToStrings {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s = sc.next();

		StringBuilder result = new StringBuilder();
		char ch = ' ';
		int num = 0;

		for (int i = 0; i < s.length(); i++) {
			if (Character.isLetter(s.charAt(i))) {
				ch = s.charAt(i);
				num = 0;
			} else {
				num = num * 10 + (s.charAt(i) - '0');
			}

			if (i == s.length() - 1 || Character.isLetter(s.charAt(i + 1))) {

				for (int j = 0; j < num; j++) {
					result.append(ch);
				}
			}
		}

		System.out.println(result);
	}
}