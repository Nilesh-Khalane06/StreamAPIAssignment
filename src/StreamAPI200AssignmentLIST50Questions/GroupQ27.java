package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//Group a list of strings by their first letter using Collectors.groupingBy() 
public class GroupQ27 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry","Shubham" ,"Banana", "Strawberry", "Apple", "Kiwi", "Orange");
//		
//		Map<Character, List<String>> la=list.stream()
//				.collect(Collectors.groupingBy(x->x.charAt(0)));
//		
//		System.out.println(la);
		
		Map<Object, List<String>> la=list.stream().collect(Collectors.groupingBy(x->x.charAt(0)));
		System.out.println(la);
	}

}
