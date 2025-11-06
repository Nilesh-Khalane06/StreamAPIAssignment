package StreamAPI200AssignmentSET50Q;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

//Given a Set<String> , create a Map<String, Integer> (key = string, value =
//length).
public class StringlengthQ21 {
	public static void main(String[] args) {
		Set<String> set=new LinkedHashSet<>(Arrays.asList("Nilesh","chetan","gopal"));
		
		Map<String, Integer> m=set.stream()
				.collect(Collectors.toMap(null, null))		
	}

}
