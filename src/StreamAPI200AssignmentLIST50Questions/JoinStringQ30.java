package StreamAPI200AssignmentLIST50Questions;
//30. Join all strings in a list with “ - ” as separator using Collectors.joining() .

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoinStringQ30 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Banana", "Strawberry", "Apple", "Kiwi", "Orange");
		
		String result= list.stream().collect(Collectors.joining("-"));
		System.out.println(result);
		
	}

}
