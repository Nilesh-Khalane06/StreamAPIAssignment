package StreamAPIAssignment;

import java.util.Arrays;
import java.util.List;

// Print all words that start with 'a'
public class StartWithA {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi",
				"melon", "apple", "mango");
		
		//using for loop
		for (String str : words) {
			if(str.startsWith("a")) {
				System.out.println(str);
				
			}
			
			
		}
		
		System.out.println("====");
		//using streamAPI
		
		words.stream()
		.filter(x->x.startsWith("a"))
		.distinct()
		.forEach(System.out::println);
	}

}
