package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;

//Given a list of strings, filter those starting with the letter “A”
public class StartWithAQ4 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Banana", "Strawberry", "Apple", "Kiwi", "Orange");
		
		list.stream().filter(x->x.startsWith("A")).forEach(x->System.out.println(x));
	}

}
