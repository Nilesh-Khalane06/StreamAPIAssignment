package StreamAPI200AssignmentSET50Q;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

//Convert a Set<Integer> to a comma-separated string using
//Collectors.joining() .
public class SeparatedQ13 {
	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>(Arrays.asList(2, 1, 5, 3, 12, 6, 7, 3, 4, 9, 5));
		
		String l=set.stream()
		.map(String::valueOf)
		.collect(Collectors.joining(","));
		
		System.out.println(l);

	}

}
