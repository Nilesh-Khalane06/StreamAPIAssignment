package StreamAPI200AssignmentSET50Q;
//7. Remove all null or empty strings from a Set<String> using streams.

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveQ7 {
	public static void main(String[] args) {
		Set<String> set = new HashSet<>(Arrays.asList("nilesh", "ajay", " ", "", "arun", "gopal", "chetan"));

		set.stream().filter(x -> x != null && !x.isEmpty()).forEach(System.out::println);

	}

}
