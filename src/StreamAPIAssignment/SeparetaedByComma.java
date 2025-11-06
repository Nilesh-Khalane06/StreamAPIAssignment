package StreamAPIAssignment;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

//Join all words into a single string separated by commas
////Expected output: apple, banana, mango, ...
///
public class SeparetaedByComma {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		// using for loop
		String s = "";
		for (String str : words) {
			s = s + str + ",";
		}
		System.out.println(s);
		System.out.println("=======");
		// using streamAPI
		Optional<String> combine=words.stream()
		.reduce((x,y)->x+","+y);
		System.out.println(combine.get());
	}

}
