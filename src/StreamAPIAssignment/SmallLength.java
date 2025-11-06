package StreamAPIAssignment;
//Find the shortest word
////Expected output: kiwi

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SmallLength {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		//using for loop
		String smaller=words.get(0);
		for (String str : words) {
			if(str.length()<smaller.length()) {
				smaller=str;
				
				
			}
			
		}
		System.out.println(smaller);
		System.out.println("=========");
		//using streamAPI
		
		String smallerword=words.stream()
				.min(Comparator.comparing(String::length)).get();
		System.out.println(smallerword);
	}

}
