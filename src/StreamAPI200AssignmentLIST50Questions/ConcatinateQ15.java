package StreamAPI200AssignmentLIST50Questions;
//Concatenate all strings in a list into a single comma-separated string.
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConcatinateQ15 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Banana", "Strawberry", "Apple", "Kiwi", "Orange");
		
		String result=list.stream().collect(Collectors.joining(","));
		System.out.println(result);

	}

}
