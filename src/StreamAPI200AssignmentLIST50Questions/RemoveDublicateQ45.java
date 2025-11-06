package StreamAPI200AssignmentLIST50Questions;
//45. Given a list of strings, remove duplicates ignoring case sensitivity.

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDublicateQ45 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Kiwi", "Papaya", "Apple", "Kiwi", "Orange");
		
		List<String> update=list.stream()
				.map(String::toLowerCase)
				.distinct()
				.collect(Collectors.toList());
		
		System.out.println(update);
		
	}
	


}
