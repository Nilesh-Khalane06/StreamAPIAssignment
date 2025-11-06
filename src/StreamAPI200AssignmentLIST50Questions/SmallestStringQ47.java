package StreamAPI200AssignmentLIST50Questions;
//47. Find the shortest string in a list using Stream API.

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SmallestStringQ47 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Kiwi", "Papaya", "Apple", "Kiwi", "Orange");

//		String a=list.stream()
//		.min(Comparator.comparing(String::length))
//		.get();
//		
//		System.out.println("Smallest String: "+a);
		
		//Another way
		int length=list.stream()
				.mapToInt(String::length)
				.min()
				.orElse(0);
		
		//check with another that has the same length
		
		List<String> a=list.stream()
		.filter(x->x.length()==length)
		.collect(Collectors.toList());
		
		System.out.println("smallest length:"+length);
		System.out.println("smallest String: "+a);
	}

}
