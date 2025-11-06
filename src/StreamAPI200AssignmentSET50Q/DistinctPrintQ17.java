package StreamAPI200AssignmentSET50Q;
//17. Print only distinct lowercase versions of all strings in a Set<String> .

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class DistinctPrintQ17 {
	public DistinctPrintQ17() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		Set<String> set=new HashSet<>(Arrays.asList("Nilesh","Ajay","Arun","Gopal","Nilesh"));
		
		set.stream()
		.map(x->x.toLowerCase())
		.distinct()
		.forEach(System.out::println);


	}

}
