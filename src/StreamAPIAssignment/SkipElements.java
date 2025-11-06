package StreamAPIAssignment;
//Skip the first 3 elements and print the rest
////Expected output: [orange, grape, kiwi, melon, apple, mango]

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SkipElements {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		//using for loop
		List<String> list=new ArrayList<>();
		
			for(int i=3;i<words.size();i++) {
				list.add(words.get(i));
			
		}
		System.out.println(list);
		
		
		//Using the StreamAPI
	List<String> l	=words.stream().skip(3).toList();
	System.out.println(l);
	}

}
