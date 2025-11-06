package StreamAPI200AssignmentLIST50Questions;
//32. From a list of names, find those that contain the letter “e” and are longer than 4 characters.

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class SortedQ32 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Banana", "Strawberry", "Apple", "Kiwi", "Orange","eye");

		 List<String> la=list.stream()
				 .filter(x->x.toLowerCase().contains("e")&&x.length()>4)
				 .collect(Collectors.toList());
		 
		 System.out.println(la);
	}

}
