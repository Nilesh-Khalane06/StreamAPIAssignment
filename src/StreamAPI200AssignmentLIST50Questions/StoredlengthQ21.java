package StreamAPI200AssignmentLIST50Questions;
//21. Given a list of words, create a list of their lengths using map() .

import java.util.Arrays;
import java.util.List;

public class StoredlengthQ21 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Banana", "Strawberry", "Apple", "Kiwi", "Orange");
		
		List<Integer> len=list.stream().map(x->x.length()).toList();
		System.out.println(len);

	}

}
