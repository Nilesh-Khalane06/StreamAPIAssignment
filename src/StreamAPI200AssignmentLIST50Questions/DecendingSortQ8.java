package StreamAPI200AssignmentLIST50Questions;
//. Sort a list of strings in descending order using streams.

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class DecendingSortQ8 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(42, 17, 3, 27, 24, 91, 6, 33, 70, 12, 65, 89, 8, 19, 53, 17, 6);

		List<Integer> s = list.stream().sorted(Comparator.reverseOrder()).toList();
		System.out.println(s);

	}

}
