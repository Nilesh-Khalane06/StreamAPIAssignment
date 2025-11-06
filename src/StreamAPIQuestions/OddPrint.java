package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;

//count odd integers from list of integer
public class OddPrint {
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		
		for (Integer i : numbers) {
			if(i%2==1) {
				System.out.println(i);
			}
			
		}
		
		numbers.stream()
		.filter(x->x%2==1)
		.forEach(x->System.out.println(x));
	}

}
