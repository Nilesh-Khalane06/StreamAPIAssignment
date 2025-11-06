package StreamAPI200AssignmentLIST50Questions;
//23. Find the average of all integers in a list using streams.

import java.util.Arrays;
import java.util.List;

public class AverageQ23 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7);
//		
		//1.way
//		int sum =list.stream().reduce(0,(x,y)->x+y);
//		double avg=(double)sum/list.size();
//		
//		System.out.println("Avg is all integer is a: "+avg);
		
		//2.way
		double avg=list.stream().mapToInt(x->x)
				.average()
				.getAsDouble();
		
		System.out.println("Average of the integers is: "+avg);

	}

}
