package StreamAPI200AssignmentSET50Q;
//9. Find the minimum element in a Set<Integer> using streams.

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class MinimumQ9 {
	public static void main(String[] args) {
		Set<Integer>set=new HashSet<>(Arrays.asList(2,1,5,3,12,6,7,3,4,9,5));
		
		Optional<Integer> l=set.stream()
		.min(Comparator.naturalOrder());
		
		l.ifPresent(x->System.out.println("Minimum is: "+x));
		
		

	}

}
