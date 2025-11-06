package StreamAPI200AssignmentSET50Q;
//12. Check if all elements in a Set<Integer> are positive numbers.

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class PositiveQ12 {
	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>(Arrays.asList(2, 1, 5, 3, 12, 6, 7, 3, 4, 9, 5));

		boolean b = set.stream().allMatch(x -> x > 0);
		if (b) {
			System.out.println("All number are posive");
		} else {
			System.out.println("at least one elements is a negative");
		}

	}

}
