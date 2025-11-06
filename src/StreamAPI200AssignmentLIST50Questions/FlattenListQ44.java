package StreamAPI200AssignmentLIST50Questions;
//44. Flatten a list of arrays into a single list using Stream API.

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FlattenListQ44 {
	public static void main(String[] args) {
		List<List<Integer>> list=Arrays.asList(
				Arrays.asList(1,2,3),
				Arrays.asList(4,5,6)
				);
		
		List<Integer> l=list.stream()
		.flatMap(x->x.stream())
		.collect(Collectors.toList());
		
		
		System.out.println(l);
	}

}
