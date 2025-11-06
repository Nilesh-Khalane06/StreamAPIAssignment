package StreamAPI200AssignmentSET50Q;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

//3. Filter and print only even numbers from a Set<Integer> .

public class EvenPrintQ3 {
	public static void main(String[] args) {
		Set<Integer> set=new HashSet<>(Arrays.asList(1,2,3,4,5,7,8,3));
		
		set.stream()
		.filter(x->x%2==0)
		.forEach(System.out::println);
	}

}
