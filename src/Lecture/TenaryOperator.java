package Lecture;

import java.util.Arrays;
import java.util.List;

public class TenaryOperator {
	public static void main(String[] args) {
		
		List<String> l=Arrays.asList("Nilesh","Nayan","Nil","chetan","gopal");
		
		l.stream()
		.filter(x->x.toLowerCase().startsWith("n"))
		.forEach(x->System.out.println(x));
				
	}

}
