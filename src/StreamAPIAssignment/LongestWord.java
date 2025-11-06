package StreamAPIAssignment;

import java.util.Arrays;
import java.util.List;

//Find the longest word
////Expected output: banana
public class LongestWord {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		String longest=words.get(0);

		//using for loop
		for (String str : words) {
			if(str.length()>longest.length()) {
				longest=str;
				
			}
			
		}
		System.out.println("Longest String is: "+longest);
		
		System.out.println("==========");
		//using streamAPI
	String longestword=	words.stream()
		.max((a,b)->Integer.compare(a.length(),b.length()))
		.get();
	System.out.println(longestword);
	}

}
