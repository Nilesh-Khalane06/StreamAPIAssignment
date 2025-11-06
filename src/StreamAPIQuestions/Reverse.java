package StreamAPIQuestions;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//sort the list in the reverse order
public class Reverse {
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		
		//using the enhanace for loop
		
		Collections.reverse(numbers);
		
		for (Integer i : numbers) {
			System.out.println(i+" ");
			
		}
		
		for(int i=numbers.size()-1;i>=0;i--) {
			System.out.println(numbers.get(i)+" ");
			
		}
		System.out.println("Using stream");
		
		numbers.stream()
		.sorted(Comparator.reverseOrder())
		.forEach(System.out::println);
		
		
	}

}
