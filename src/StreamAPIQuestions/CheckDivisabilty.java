package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;

//check if any number is divisible by 7 op->true
public class CheckDivisabilty {
	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		
		//using foreach
		boolean found=false;
		for (Integer i : numbers) {
			if(i%7==0) {
				found=true;
				break;
			}
			
		}
		System.out.println("any number is divisible by 7 : "+found);
		
		//using stream
		System.out.println("using stream");
		
		boolean b=numbers.stream()
		.anyMatch(x->x%7==0);
		
		System.out.println("any number is divisible by 7 : "+b);
	}

}
