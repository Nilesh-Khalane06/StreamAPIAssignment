package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;

//check all elements is positive or not->true or false
public class CheckPositive {
	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
	
		//using foreach
		boolean found=true;
		for (Integer i : numbers) {
			if(i<=0){
			 found=false;
			 break;
				 
			}
		}
		System.out.println("All numbers are positive: "+found);
		
		//using stream
		System.out.println("using stream");
		
		boolean b=numbers.stream()
		.allMatch(x->x>0);
		System.out.println("All numbers are positive: "+b);
		
	}

}
