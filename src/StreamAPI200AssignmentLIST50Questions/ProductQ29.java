package StreamAPI200AssignmentLIST50Questions;
//Given a list of integers, find the product of all numbers using reduce() .

import java.util.Arrays;
import java.util.List;

public class ProductQ29 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7);
		
		int product=list.stream().reduce(1,(x,y)->x*y);
		System.out.println(product);

	}

}
