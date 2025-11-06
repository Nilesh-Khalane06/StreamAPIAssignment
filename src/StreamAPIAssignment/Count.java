package StreamAPIAssignment;

import java.util.Arrays;
import java.util.List;

//Count how many times "apple" appears
public class Count {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		int count=0;
		//using for loop
		for (String str : words) {
			if(str.equals("apple")) {
				count++;
			}
			
		}
		System.out.println("apple appear: "+count);
		System.out.println("================");
		//using streamAPI
		
		long l=words.stream().filter(x->x.contains("apple")).count();
		System.out.println("apple appear: "+l);
	}

}
