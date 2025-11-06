package StreamAPI200AssignmentLIST50Questions;
//Given a list of numbers, find the second highest number using streams.

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindSecondLargestQ24 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7,1);
		
		
		int a=list.stream().sorted(Comparator.reverseOrder())//sort the decending order
		.skip(1)//skip the first elements(skip largest)
		.findFirst()//search the first elements
		.get();//get that the first number
		
		System.out.println("second largest elements: "+a);

	}

}
