package StreamAPI200AssignmentLIST50Questions;
//Check if any number in a list is divisible by 7 using streams.

import java.util.Arrays;
import java.util.List;

public class CheckDivisibleQ17 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7);
		
		 boolean b=list.stream().anyMatch(x->x%7==0);
		 System.out.println(b);

	}

}
