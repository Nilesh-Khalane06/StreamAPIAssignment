package StreamAPI200AssignmentLIST50Questions;
//43. Given a list of sentences, count how many times each word occurs.

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WordCountQ43 {
public static void main(String[] args) {
	List<String> sentences = Arrays.asList("I have two apples", "There i are  students", "He bought apple");

	Map<String, Long> l= sentences.stream()
	 .flatMap(x->Arrays.stream(x.split(" ")))
	 .collect(Collectors.groupingBy(word->word.toLowerCase(),Collectors.counting()));
	
	l.forEach((word,count)->System.out.println(word+" == "+count));
}	
	

}
