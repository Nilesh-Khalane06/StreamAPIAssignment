package StreamAPI200AssignmentLIST50Questions;
//Convert a list of strings into a Map<String, Integer> where key = string, value =
//its length.

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MapQ26 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Banana", "Strawberry", "Apple", "Kiwi", "Orange");
		
		Map<String, Integer> la=list.stream()
				.collect(Collectors.toMap(x->x,x->x.length()));
		System.out.println(la);
	

	}

}
