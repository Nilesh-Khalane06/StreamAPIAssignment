package StreamAPI200AssignmentSET50Q;
//14. Create a new Set<Integer> containing only odd numbers from an existing set.

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class OddQ14 {
	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>(Arrays.asList(2, 1, 5, 3, 12, 6, 7, 3, 4, 9, 5));
		
		Set<Integer> s=set.stream()
				.filter(x->x%2==1)
				.collect(Collectors.toSet());
		
		System.out.println(s);

	}

}
