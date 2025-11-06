package StreamAPI200AssignmentSET50Q;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

//5. Convert a Set<Integer> to a sorted list using Stream API.

public class SortQ5 {
	public static void main(String[] args) {
		Set<Integer>set=new HashSet<>(Arrays.asList(2,1,5,3,12,6,7,3,4,9,5));
		
		List<Integer> sorted=set.stream()
				.sorted()
				.toList();
		System.out.println(sorted);
	}

}
