package StreamAPI200AssignmentSET50Q;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

//2. Convert all strings in a Set<String> to uppercase using streams.

public class StringUpperQ2 {
	public static void main(String[] args) {
		Set<String> set=new HashSet<>(Arrays.asList("nil","gopal","chetan"));
		
		set.stream()
		.map(x->x.toUpperCase())
		.forEach(x->System.out.println(x));
	}

}
