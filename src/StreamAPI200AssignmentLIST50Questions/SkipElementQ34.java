package StreamAPI200AssignmentLIST50Questions;
//34. Skip the first 3 elements in a list and print the rest.

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SkipElementQ34 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7);
		
		List<Integer> la=list.stream()
				.skip(3)
				.collect(Collectors.toList());
		System.out.println(la);

	}

}
