package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;

// Use listInteger(provided at top of doc), square every element in list and sum all of them, print
//sum over console.
public class SquareSum {
	public static void main(String[] args) {
		
		List<Integer> listInteger = Arrays.asList(2,4,6,8,10);
		int sum=0;
		for (Integer i : listInteger) {
			int result=i*i;
			sum=sum+result;
			
		}
		System.out.println("Sum of the square is: "+sum);
		
		//using stream
		
		int result=listInteger.stream()
		.map(x->x*x).mapToInt(x->x).sum();
		System.out.println("sum of the square is: "+result);
		
	}
	
	
	
}
