package StreamAPIAssignment;

import java.util.Arrays;
import java.util.List;

//Convert all strings to lowercase and store it in list
public class LowerCase {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("APPLE", "BANANA", "MANGO", "ORANGE", "GRAPE", "KIWI", "MELON", "APPLE",
				"MANGO");
		//using for loop
		
		for (String str : words) {
			System.out.println(str.toLowerCase());
			
		}
		System.out.println("=====");
		//using StreamAPI
		words.stream()
		.map(x->x.toLowerCase())
		.toList()
		.forEach(x->System.out.println(x));
	}

}
