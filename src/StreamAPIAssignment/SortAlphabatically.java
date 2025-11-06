package StreamAPIAssignment;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

//Sort the list alphabetically
public class SortAlphabatically {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		//using forloop
		Set<String> sort= new TreeSet<String>();
		
		for (String str : words) {
			sort.add(str);
			
		}
		for (String string : sort) {
			System.out.println(string);
			
		}
		System.out.println("===========");
		
		//using streamAPI
		words.stream()
		.sorted()
		.forEach(System.out::println);
		
	}

}
