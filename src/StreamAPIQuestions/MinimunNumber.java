package StreamAPIQuestions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

//find the minimum number
public class MinimunNumber {
	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		int min = numbers.get(0);
		for (Integer i : numbers) {
			if (i<min) {
				min = i;

			}

		}
		System.out.println("Minimum is: " + min);

		System.out.println("using stream ");

		Optional<Integer> a = numbers.stream().min(Comparator.naturalOrder());
		System.out.println(a.get());//numbers.stream().min(Integer::compare).get();
		//a.ifPresent(x->System.out.println("minimum is: "+x));
	}

}
