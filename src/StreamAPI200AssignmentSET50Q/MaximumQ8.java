package StreamAPI200AssignmentSET50Q;
//8. Find the maximum element in a Set<Integer> using streams.

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class MaximumQ8 {
	public static void main(String[] args) {
		Set<Integer> set=new HashSet<>(Arrays.asList(1,2,3,4,5,7,8,3));
		
		Optional<Integer> a=set.stream()
				.max(Comparator.naturalOrder());
				a.ifPresent(x->System.out.println("Maximum is: "+x));
	

	}

}
