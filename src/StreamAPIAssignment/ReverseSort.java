package StreamAPIAssignment;
//Sort the list in reverse alphabetical order

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class ReverseSort {
	public static void main(String[] args) {
		List<String> words = Arrays.asList("apple", "banana", "mango", "orange", "grape", "kiwi", "melon", "apple",
				"mango");
		//using forloop
		Set<String> sort= new TreeSet<String>(Comparator.reverseOrder());
		
		for (String string : words) {
			sort.add(string);
			
		}
		for (String string : sort) {
			System.out.println(string);
			
		}
		System.out.println("==============");
		
		//using StreamAPI
		words.stream()
		.sorted(Comparator.reverseOrder())
		.forEach(System.out::println);
	}

}
