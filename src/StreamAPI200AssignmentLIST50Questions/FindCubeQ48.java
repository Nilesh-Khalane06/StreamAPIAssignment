package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//48. Given a list of integers, create a map of number → its cube.
public class FindCubeQ48 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7);
		
		Map<Integer, Integer> l=list.stream()
				.collect(Collectors.toMap(x -> x,y -> y * y * y));
		
		
		System.out.println(l);

	}

}
