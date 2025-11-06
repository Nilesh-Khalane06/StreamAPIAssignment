package StreamAPI200AssignmentLIST50Questions;
//50. Given a list of integers, check if the list is sorted using Stream operations.

import java.util.Arrays;
import java.util.List;

public class SortedQ50 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7,1);
		
		boolean sort=list.stream()
				.sorted()
				.toList()
				.equals(list);
		if(sort) {
			System.out.println("List is sorted");	
		}else {
			System.out.println("List is not sort");
		}

	}

}
