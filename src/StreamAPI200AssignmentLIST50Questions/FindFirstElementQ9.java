package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;

//Find the first element in a list using Stream API.
public class FindFirstElementQ9 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(42, 17, 3, 27, 24, 91, 6, 33, 70, 12, 65, 89, 8, 19, 53, 17, 6);
		
		list.stream().limit(1).forEach(x->System.out.println("first Elments is: "+x));

	}

}
