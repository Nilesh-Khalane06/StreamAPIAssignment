package StreamAPI200AssignmentSET50Q;
//10. Calculate the sum of all integers in a Set<Integer> using reduce() .

import java.util.Arrays;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class SumQ10 {
	public static void main(String[] args) {
		Set<Integer>set=new HashSet<>(Arrays.asList(2,1,5,3,12,6,7,3,4,9,5));
		
		Optional<Integer> sum=set.stream()
		.reduce((x,y)->x+y);
		
		   // Handle Optional to print sum or indicate an empty set
        sum.ifPresentOrElse(
            result -> System.out.println("Sum is: " + result),
            () -> System.out.println("Set is empty")
        );

	}

}
