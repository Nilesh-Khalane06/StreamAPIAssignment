package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Remove all null or empty strings from a list using streams.
public class RemoveEmptyStringQ6 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry","", "Banana", "Strawberry", "","Apple", "Kiwi", "Orange");
		
		List<String> update=list.stream().filter(x->x!=null&& !x.trim().isEmpty()).collect(Collectors.toList());
		System.out.println(update);
		
		
	}

}
