package StreamAPI200AssignmentSET50Q;
//19. Limit a stream from a Set<Integer> to the first 3 elements and print them.

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class FirstprintQ19 {
	public static void main(String[] args) {
		Set<Integer>set=new LinkedHashSet<>(Arrays.asList(2,1,0,3,12,6,7,3,4,9,1));
		
		set.stream()
		.limit(3)
		.forEach(System.out::println);

	}

}
