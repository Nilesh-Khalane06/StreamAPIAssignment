package StreamAPIAssignment;
//Remove duplicates from the list
//Expected output: [apple, banana, mango, orange, grape, kiwi, melon]

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicate {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		//using for loop
		Set<String> uniqeword=new HashSet<>();
		for (String string : words) {
			uniqeword.add(string);
			
		}
		for (String str : uniqeword) {
			System.out.println(str);
			
		}
		System.out.println("=============");
		//using streamAPI
		
		words.stream()
		.distinct()
		.forEach(x->System.out.println(x));
	}

}
