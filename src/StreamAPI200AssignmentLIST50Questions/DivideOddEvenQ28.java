package StreamAPI200AssignmentLIST50Questions;
//Partition a list of integers into even and odd using partitioningBy() .

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DivideOddEvenQ28 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7);
		
	Map<Boolean, List<Integer>> la=list.stream().collect(Collectors.partitioningBy(x->x%2==0));
	
	System.out.println("Even number: "+la.get(true));
	System.out.println("Odd Number: "+la.get(false));

	}

}
