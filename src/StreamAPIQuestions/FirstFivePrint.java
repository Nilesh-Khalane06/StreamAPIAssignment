package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;

//get the first five elements
public class FirstFivePrint {
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		
		List<Integer> firstfive=numbers.subList(0,5);
		for (Integer i : firstfive) {
				System.out.println(i);
			
			
		}

		System.out.println("using Stream");
		
		numbers.stream()
		.limit(5)
		.forEach(System.out::println);
	}

}
