package com.strings.task_24_11_2026;
/*
 * *Today's Assignment* 

 *Java* 

1.Remove All Duplicate Characters From a String
       Input:  "programming"   Output: "progamin"

2.Arrange Words Based on Numbers in the Sentence
Example: Input: "going3 to4 Hyderabad5 i1 am2" → Output: "i am to going Hyderabad"
 */

import java.util.TreeMap;

public class ArrangeStringsInOrder {
	public static void main(String[] args) {

		String s = "going3 to4 Hyderabad5 i1 am2";

		String[] arr = s.split(" ");

		TreeMap<Integer, String> map = new TreeMap<>();

		for (String word : arr) {

			String str = "";
			String num = "";

			for (char ch : word.toCharArray()) {
				if (Character.isDigit(ch)) {
					num += ch;
				} else {
					str += ch;
				}
			}

			map.put(Integer.parseInt(num), str);
		}

		System.out.println(String.join(" ", map.values()));
	}
}