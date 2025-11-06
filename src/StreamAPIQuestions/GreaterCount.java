package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;

//count how many numbers are greater than 4
public class GreaterCount {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		int count=0;
		
		for (Integer i : numbers) {
			if(i>4) {
				count++;
				
			}
			
		}
		System.out.println("Total "+count+" are greater than 4");
		
		System.out.println("using stream");
		
		long a=numbers.stream()
		.filter(x->x>4)
		.count();
		
		System.out.println("total "+a+" number is greater than 4");
	}
	

}
