package StreamAPI200AssignmentLIST50Questions;
//Count how many elements are in a list using Stream API.

import java.util.Arrays;
import java.util.List;

public class CountQ12 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(42, 17, 3, 27, 24, 91, 6, 33, 70, 12, 65, 89, 8, 19, 53, 17, 6);
		
	long l=	list.stream().count();
	System.out.println("total Elements is the list: "+l);

	}

}
