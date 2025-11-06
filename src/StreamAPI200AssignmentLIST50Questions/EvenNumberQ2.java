package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;

//Given a list of integers, print only even numbers using streams
public class EvenNumberQ2 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(42, 17, 3, 27, 24, 91, 6, 33, 70, 12, 65, 89, 8, 19, 53, 17, 6);
		
		list.stream().filter(x->x%2==0).forEach(x->System.out.println(x));
	}

}
