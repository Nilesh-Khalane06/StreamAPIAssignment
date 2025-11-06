package StreamAPI200AssignmentLIST50Questions;
//. Get the sum of all integers in a list using reduce()
import java.util.Arrays;
import java.util.List;

public class SumQ19 {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2, 3, 5, 8, 4, 11, 34, 6,7);
		
		int sum=list.stream().reduce(0, (x,y)->x+y);
		System.out.println("Total sum : "+sum);

	}

}
