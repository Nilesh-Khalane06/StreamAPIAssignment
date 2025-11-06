package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;

//Convert a list of integers into a list of their squares
public class SquareQ16 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6);

		List<Integer> l = list.stream().map(x -> x * x).toList();
		
		System.out.println(l);

	}

}
