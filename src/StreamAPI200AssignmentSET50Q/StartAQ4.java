package StreamAPI200AssignmentSET50Q;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

//4. Count how many strings in a Set<String> start with the letter “A”.

public class StartAQ4 {
	public static void main(String[] args) {
		Set<String> set=new HashSet<>(Arrays.asList("nilesh","ajay","arun","gopal","chetan"));
		
		long a=set.stream()
				.filter(x->x.toLowerCase().startsWith("a"))
				.count();
		
		System.out.println("total string is: "+a);
		
	}

}
