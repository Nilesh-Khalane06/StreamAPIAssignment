package StreamAPIAssignment;

import java.util.Arrays;
import java.util.List;

//Check if all words have more than 3 letters
////Expected output: true
public class LengthThree {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		boolean b = false;
		for (String str : words) {
			if (str.length() > 3) {
				b = true;
				break;

			}

		}
		System.out.println(b);
		System.out.println("==========");
		// using streamAPI
		boolean b1 = words.stream().anyMatch(x -> x.length() > 3);
		System.out.println(b1);
	}

}
