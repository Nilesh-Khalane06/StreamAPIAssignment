package StreamAPIAssignment;

import java.util.*;
import java.util.stream.Collectors;

public class GroupBy {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");

		// using for loop
		Map<Integer, List<String>> a = new HashMap<>();

		for (String word : words) {
			int len = word.length();

			if (!a.containsKey(len)) {
				a.put(len, new ArrayList<>());
			}

			a.get(len).add(word);

		}

		System.out.println(a);

		System.out.println("==========");

		// using Stream API
		Map<Integer, List<String>> m = words.stream().collect(Collectors.groupingBy(String::length));
		System.out.println(m);
	}
}
