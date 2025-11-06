package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;
//Given a list of strings, convert all to uppercase using streams.

public class UppercaseQ3 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Banana", "Strawberry", "Apple", "Kiwi", "Orange");
		
		list.stream().map(x->x.toUpperCase()).forEach(System.out::println);
	}

}
