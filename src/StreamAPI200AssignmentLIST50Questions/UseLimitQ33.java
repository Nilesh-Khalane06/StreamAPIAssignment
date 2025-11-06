package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//Limit the stream to the first 5 elements and collect them into a list
public class UseLimitQ33 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Banana", "Strawberry", "Apple", "Kiwi", "Orange","eye");
		
		List<String>la=list.stream()
				.limit(5)
				.collect(Collectors.toList());
		
		System.out.println(la);

	}

}
