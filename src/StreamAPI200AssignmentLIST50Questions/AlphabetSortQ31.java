package StreamAPI200AssignmentLIST50Questions;
//1. Remove duplicates, sort alphabetically, and collect results into a list.

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AlphabetSortQ31 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Banana", "Strawberry", "Apple", "Kiwi", "Orange");

		List<String>la=list.stream()
				.distinct()
				.sorted(Comparator.naturalOrder())
				.collect(Collectors.toList());
		
		System.out.println(la);
						
	}

}
