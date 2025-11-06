package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;

//print number greater than 5
public class GreaterThan {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		
		for (Integer i : numbers) {
			if(i>5) {
				System.out.println(i);
			}
			
		}
		
		System.out.println("Using Stream");
		numbers.stream()
		.filter(x->x>5)
		.forEach(System.out::println);

	}

}
