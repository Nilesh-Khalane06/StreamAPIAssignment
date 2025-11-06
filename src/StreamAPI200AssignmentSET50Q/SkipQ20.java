package StreamAPI200AssignmentSET50Q;
//20. Skip the first 2 elements from a Set<Integer> stream and print the rest.

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class SkipQ20 {
	public static void main(String[] args) {
		Set<Integer>set=new LinkedHashSet<>(Arrays.asList(2,1,0,3,12,6,7,3,4,9,1));
		
		Set<Integer> l=set.stream()
		.skip(2)
		.collect(Collectors.toSet());
		System.out.println(l);

	}

}
