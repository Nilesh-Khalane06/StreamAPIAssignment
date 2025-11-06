package StreamAPI200AssignmentSET50Q;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

//1. Print all elements of a Set<Integer> using Stream API.

public class PrintQ1 {
	public static void main(String[] args) {
		Set<Integer> set= new HashSet<>(Arrays.asList(1,2,3,3,4,5));
		
		set.stream()
		.forEach(System.out::println);
		
	}

}
