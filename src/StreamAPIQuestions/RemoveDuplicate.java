package StreamAPIQuestions;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

//6. Create a integer list with duplicate and remove those with for loop and stream api.

public class RemoveDuplicate {
	public static void main(String[] args) {
		
		List<Integer> list=Arrays.asList(1,2,3,4,5,5,3,4,6,3);
		List<Integer> updatedList=new LinkedList<>();
		
		boolean found=false;
		for (Integer i : list) {
			if(!updatedList.contains(i)) {
				updatedList.add(i);
				
			}
			
		}

		System.out.println(updatedList.toString());
		
		
	list.stream()
		.distinct()
		.collect(Collectors.toList()).forEach(System.out::println);
		
		
	}

}
