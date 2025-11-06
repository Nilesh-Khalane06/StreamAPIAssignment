package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;

//Count how many numbers in a list are greater than 10.
public class CountGreaterQ5 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(42, 17, 3, 27, 24, 91, 6, 33, 70, 12, 65, 89, 8, 19, 53, 17, 6);
		
	long a=	list.stream().filter(x->x>10).count();
	System.out.println("Total "+a+" are greater than 10");
	}

}
