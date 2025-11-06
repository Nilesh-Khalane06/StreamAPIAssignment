package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//Find the second lowest number in a list using streams
public class LowestNumQ25 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7,1);
		
		int slowest=list.stream().sorted(Comparator.naturalOrder())
				.skip(1)
		.findFirst()
		.get();
		
		System.out.println("Lowest Number : "+slowest);

	}

}
