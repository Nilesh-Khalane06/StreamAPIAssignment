package StreamAPIAssignment;
//Map each word to its length and collect the result as a list

////Expected output: [5, 6, 5, 6, 5, 4, 5, 5, 5]

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class StringLengthStored {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		// using for loop
		List<Integer> la = new ArrayList<>();
		for (String str : words) {
			la.add(str.length());

		}
		System.out.println(la);
		System.out.println("=====");

		// using streamAPI

		List<Integer> a = words.stream().map(String::length).toList();
		System.out.println(a);
	}

}
