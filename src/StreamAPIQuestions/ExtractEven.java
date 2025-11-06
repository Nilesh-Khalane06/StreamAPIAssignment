package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//stored the even number into the list
public class ExtractEven {
	public static void main(String[] args) {
		
		List<Integer> list=Arrays.asList(2,4,6,8,10);
		
		for (Integer i : list) {
			if(i%2==0) {
				System.out.println(i);
			}
			
		}
		
		
		List<Integer> even=list.stream()
		.filter(x->x%2==0)
		.collect(Collectors.toList());
		System.out.println(even);
	}

}
