package StreamAPIAssignment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Filter and collect words that contain the letter 'e'
////Expected output: [apple, orange, grape, melon]
public class ContainAdd {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		//using for loop
		List<String> l=new ArrayList<>();
		
		for (String str: words) {
			if(str.contains("e")) {
				l.add(str);
				
			}
			
		}
		System.out.println(l);
		System.out.println("============");
		
		//using streamAPI
		
	List<String> la=	words.stream()
		.filter(x->x.contains("e"))
		.toList();
	System.out.println(la);
		
		
	}

}
