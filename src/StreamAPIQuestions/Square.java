package StreamAPIQuestions;

import java.util.Arrays;
import java.util.List;

//. Use listInteger(provided at top of doc) list to generate output as list
//output →4,16,36,64,100.

public class Square {
	public static void main(String[] args) {
		
		List<Integer> listInteger = Arrays.asList(2,4,6,8,10);
		for (Integer i : listInteger) {
			int result=i*i;
			System.out.println(result);
			
		}
		
		listInteger.stream()
		.map(x->x*x)
		.forEach(System.out::println);
		
		
	}

}
