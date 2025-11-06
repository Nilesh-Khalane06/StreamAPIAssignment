package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;

//Print all elements of a list using Stream API.

public class PrintAllElemententsQ1 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(42, 17, 3, 27, 24, 91, 6, 33, 70, 12, 65, 89, 8, 19, 53, 17, 6);

		 list.stream().forEach(System.out::println);
	}

}
