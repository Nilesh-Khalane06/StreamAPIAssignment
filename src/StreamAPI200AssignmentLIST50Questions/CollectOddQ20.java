package StreamAPI200AssignmentLIST50Questions;
//20. Collect only odd numbers from a list into a new list using streams.

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectOddQ20 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7);
		
		List<Integer> oddNum=list.stream().filter(x->x%2!=0).collect(Collectors.toList());
		System.out.println(oddNum);

	}

}
