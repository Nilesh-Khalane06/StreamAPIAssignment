package StreamAPI200AssignmentSET50Q;
//6. Sort elements of a Set<String> alphabetically and print them.

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class StringSortQ6 {
	public static void main(String[] args) {
		Set<String> set=new HashSet<>(Arrays.asList("nilesh","ajay","arun","gopal","chetan"));
		 
		set.stream()
		.sorted()
		.toList()
		.forEach(System.out::println);
	}

}
