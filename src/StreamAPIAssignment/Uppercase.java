package StreamAPIAssignment;

import java.util.Arrays;
import java.util.List;

//Convert all strings to uppercase and store it in list.
//Expected output: [APPLE, BANANA, MANGO, ORANGE, GRAPE, KIWI, MELON, APPLE,
//MANGO]
public class Uppercase {
	public static void main(String[] args) {

		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		
		//using for loop
		for (String str : words) {
			System.out.println(str.toUpperCase());
			
		}
		System.out.println("========");
		
		//using streamAPI
		words.stream()
		.map(x->x.toUpperCase())
		.toList()
		.forEach(x->System.out.println(x));
		
	}

}
