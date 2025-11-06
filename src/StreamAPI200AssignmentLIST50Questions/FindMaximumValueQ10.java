package StreamAPI200AssignmentLIST50Questions;
//Find the maximum value in a list of integers using streams.

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindMaximumValueQ10 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(42, 17, 3, 27, 24, 91, 6, 33, 70, 12, 65, 89, 8, 19, 53, 17, 6);
		
		list.stream().max(Comparator.naturalOrder())
		.ifPresent(x->System.out.println(x));

	}

}
