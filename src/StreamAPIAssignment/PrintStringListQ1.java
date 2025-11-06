package StreamAPIAssignment;

import java.util.Arrays;
import java.util.List;

public class PrintStringListQ1 {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi",
				"melon", "apple", "mango");
		
		//using for loop
		for (String string : words) {
			System.out.println(string);
			
		}
		System.out.println("====");
		
		//using streamAPI
		words.stream().forEach(x->System.out.println(x));
	}

}
