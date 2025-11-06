package StreamAPI200AssignmentSET50Q;
//11. Check if any element in a Set<Integer> is divisible by 5 using streams.

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class DivisibleQ11 {
	public static void main(String[] args) {
		Set<Integer>set=new HashSet<>(Arrays.asList(2,1,0,3,12,6,7,3,4,9,1));
		
		boolean b=set.stream()
		.anyMatch(x->x%5==0);
		
		if(b) {
		    System.out.println("There is at least one element divisible by 5.");
		} else {
		    System.out.println("No element is divisible by 5.");
		}

	}

}
