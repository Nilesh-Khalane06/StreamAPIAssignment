package StreamAPI200AssignmentSET50Q;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetToListQ18 {
	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>(Arrays.asList(2, 1, 0, 3, 12, 6, 7, 3, 4, 9, 1));

		List<Integer> l = set.stream().sorted().toList();

		System.out.println(l);

	}

}
