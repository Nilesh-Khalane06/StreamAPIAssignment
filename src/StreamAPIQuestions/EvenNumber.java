package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;

public class EvenNumber {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(2,4,6,8,10);
		
		list.stream()
		.filter(x->x%2==0)
		.forEach(System.out::println);
	}

}
