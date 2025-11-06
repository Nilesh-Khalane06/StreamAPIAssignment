package StreamAPI200AssignmentSET50Q;
//15. Convert a Set<String> into a Set<Integer> representing each string’s length.

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class LengthPrintQ15 {
	public static void main(String[] args) {
		Set<String> set=new HashSet<>(Arrays.asList("nilesh","ajay","arun","gopal","chetan"));
		
		Set<Integer> a=set.stream()
				.map(String::length)
				.collect(Collectors.toSet());
		
		System.out.println(a);

	}

}
