package StreamAPI200AssignmentLIST50Questions;
//42. From a list of numbers, create a list of numbers squared but only if they are even.

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SquareQ42 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7);
		
		List<Integer> l=list.stream()
		.filter(x->x%2==0)
		.map(x->x*x)
		.collect(Collectors.toList());
		
		System.out.println(l);

	}

}
