package StreamAPIAssignment;
//Check if any word contains the letter 'z'

////Expected output: false

import java.util.Arrays;
import java.util.List;


public class CheckContain {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");

		// using for loop
		boolean b = false;
		for (String str : words) {
			if (str.contains("z")) {
				b = true;
				break;

			}

		}
		System.out.println(b);
		System.out.println("====");

		// using streamAPI
		boolean b1 = words.stream().anyMatch(x -> x.contains("z"));
		System.out.println(b1);
	}

}
