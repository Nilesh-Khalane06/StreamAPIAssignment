package StreamAPI200AssignmentSET50Q;
//16. Count the total number of characters across all strings in a Set<String> .

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CountCharacterQ16 {
	public static void main(String[] args) {
		Set<String> set=new HashSet<>(Arrays.asList("nilesh","ajay","arun","gopal","chetan"));
		
		long l=set.stream()
		.mapToInt(String::length)
		.sum();
		
		System.out.println("Total character are: "+l);
		
		
		
		
		

	}

}
