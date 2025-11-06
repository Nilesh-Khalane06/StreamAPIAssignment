package StreamAPI200AssignmentLIST50Questions;
//35. Convert a list of lists into a single flat list of integers using flatMap() .

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class UseFlapmapQ35 {
	public static void main(String[] args) {
		List<List<Integer>> list=Arrays.asList(
				Arrays.asList(1,2,3),
				Arrays.asList(4,5,6)
				);
		List<Integer> update=list.stream()
			.flatMap(x->x.stream())
				.collect(Collectors.toList());
		
		System.out.println(update);
		
	
			
        
	}

}
