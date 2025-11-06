package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;

//get the last five elements
public class LastFive {
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		
		List<Integer> lastfive=numbers.subList(numbers.size()-5, numbers.size());
		
		for (Integer i : lastfive) {
			System.out.println(i);
			
		}
		
		
		//using stream
		System.out.println("Using stream");
		numbers.stream()
		.skip(5)
		.limit(5)
		.forEach(System.out::println);
		
	}

}
