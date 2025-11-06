package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;

//Check if all strings in a list have length greater than 3.
public class CheckLengthQ18 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Banana", "Strawberry", "Apple", "Kiwi", "Orange");
		
		boolean b=list.stream().allMatch(x->x.length()>3);
		System.out.println(b);

	}

}
