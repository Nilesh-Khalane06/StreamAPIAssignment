package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;
//Sort a list of integers in ascending order using streams.
public class SortintegerQ7 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(42, 17, 3, 27, 24, 91, 6, 33, 70, 12, 65, 89, 8, 19, 53, 17, 6);
		
		List<Integer >a=list.stream().sorted().toList();
		System.out.print(a);
	}

}
