package StreamAPIAssignment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Get the first 3 elements of the list
////Expected output: [apple, banana, mango]
public class GetFirstELements {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		//using forLoop
		List<String> list=new ArrayList<>();
		for (int i=0;i<3;i++) {
			list.add(words.get(i));	
			
		}
		System.out.println(list);
		
		//using StreamAPI
		List<String> l=words.stream()
		.limit(3)
		.toList();
		System.out.println(l);
	}

}
