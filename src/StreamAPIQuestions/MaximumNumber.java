package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

//find the maximum number
public class MaximumNumber {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		int max=0;
		for (Integer i : numbers) {
			if(i>max) {
				max=i;
			}
			
		}
		System.out.println("maximum number is: "+max);
		
		System.out.println("Using the stream");
		
		Optional<Integer> a =numbers.stream()
		.reduce(Integer::max);
		
		System.out.println(a);
		a.ifPresent(x->System.out.println("maximum :"+x));
	}

}
