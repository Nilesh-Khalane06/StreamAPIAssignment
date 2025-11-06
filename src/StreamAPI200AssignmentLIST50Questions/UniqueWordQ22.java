package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

//. Given a list of sentences, extract all unique words using flatMap() 
public class UniqueWordQ22 {
	public static void main(String[] args) {
		List<String> sentences = Arrays.asList("I have 2 apples", "There are 5 students in the class.",
				"He bought 10 pens for 50 rupees.");
		
		List<String> uniquList=sentences.stream()
		.flatMap(x->Arrays.stream(x.split(" ")))
		.distinct()
		.collect(Collectors.toList());
		
		System.out.println(uniquList);
		
	}

}
