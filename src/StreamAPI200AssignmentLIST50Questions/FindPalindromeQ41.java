package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//41. Find all strings that are palindromes from a given list.

public class FindPalindromeQ41 {
	public static void main(String[] args) {
		List<String> list=Arrays.asList("nayan","nilesh","mam","chetan","gopal");
		
		List<String> l=list.stream()
				.filter(str->str.equalsIgnoreCase(new StringBuilder(str).reverse().toString()))
				.collect(Collectors.toList());
		
		System.out.println("Palindrome Strings: "+l);
				
	}

}
