package StreamAPIAssignment;

import java.util.Arrays;
import java.util.List;

//Count words with length exactly 5
////Expected output: 2 (grape, mango)
///
public class Lengthount {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		//using for loop
		int count=0;
		for (String str : words) {
			if(str.length()==5) {
				count++;
			}
			
			
		}
		System.out.println("Total: "+count);
		System.out.println("==========");
		
		//using streamAPI
		
		long l= words.stream().filter(x->x.length()==5).count();
		System.out.println("Total: "+l);
	}

}
