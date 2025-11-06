package IntermediateOperator;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

//intermediate operator
public class Examples {
	public static void main(String[] args) {
		
		//1.filter
		List<String> list=Arrays.asList("Arun","Nilesh","Chetan","Ajay");
		
		Stream<String> filtredStream=list.stream()
				.filter(x->x.startsWith("A"));
		
		long res=list.stream().filter(x->x.startsWith("A")).count();
		System.out.println(res);
		
				
	}

}
