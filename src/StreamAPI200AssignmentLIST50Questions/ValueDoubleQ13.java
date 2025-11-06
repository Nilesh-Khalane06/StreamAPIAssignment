package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;

//Given a list of integers, double each value using map() 
public class ValueDoubleQ13 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(42, 17, 3, 17, 24, 91, 6, 33, 70, 12, 65, 89, 8, 89, 53, 17, 6);

		List<Integer> l = list.stream().map(x -> x * 2).toList();
		System.out.println(l);

	}

}
