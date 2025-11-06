package StreamAPIAssignment;

import java.util.Arrays;
import java.util.List;

//Print all words with length greater than 5.
public class GreaterThanLength {

	public static void main(String[] args) {

		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		
		//using for loop
		for (String str : words) {
			if(str.length()>5) {
				System.out.println(str);
				
			}
			
		}
		System.out.println("============");
		//using streamAPI
		
		words.stream()
		.filter(x->x.length()>5)
		.forEach(x->System.out.println(x));
		
	}

}
