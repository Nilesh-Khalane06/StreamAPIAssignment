package StreamAPI200AssignmentLIST50Questions;
//14. Filter and print only unique elements from a list using distinct() .

import java.util.Arrays;
import java.util.List;

public class UniqueValueQ14 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(42, 17, 3, 17, 24, 91, 6, 33, 70, 12, 65, 89, 8, 89, 53, 17, 6);
		
		List<Integer>l=list.stream().distinct().toList();
		System.out.println(l);

	}

}
