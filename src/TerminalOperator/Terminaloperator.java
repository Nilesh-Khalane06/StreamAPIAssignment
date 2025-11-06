package TerminalOperator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//terminal operator
public class Terminaloperator {
	public static void main(String[] args) {
		
		List<Integer> list=Arrays.asList(1,2,3,4,5,6);
		
		//1.collect
//		System.out.println(list.stream()
//		.skip(2)
//		.collect(Collectors.toList()));
//		list.stream().skip(1).toList();
//		//2.for each produce result
//		
//		list.stream().forEach(x->System.out.println(x));
		
		//3.reduce->provide some result according to the condition
//		Optional<Integer> optionalInterger=list.stream().reduce((x,y)->x+y);
//		System.out.println(optionalInterger.get());
		
		//4.count->for use the counting purpose
//		long a=list.stream().filter(x->x%2==0).count();
//		System.out.println(a);
		
		//anymatch,allmatch,nonematch-> check if the number is even to matches to the result
		//this provide boolean result 
		
//		boolean b=list.stream().anyMatch(x->x%2==0);
//		System.out.println(b);
//		
//		boolean c=list.stream().allMatch(x->x>0);
//		System.out.println(c);
//		
//		boolean d=list.stream().noneMatch(x->x<0);
//		System.out.println(d);
		
//		System.out.println(list.stream().findFirst().get());
//		System.out.println(list.stream().parallel().findAny().get());//difference in the parallel stream.
		
//		Object[] arr=Stream.of(1,3,4).toArray();
//		System.out.println(Arrays.toString(arr));//print the result 1,3,4
		
//		//8.min and max
//		System.out.println("max: "+Stream.of(2,4,5).max(Comparator.naturalOrder()));
//		
//		System.out.println("min: "+Stream.of(3,5,6).min(Comparator.naturalOrder()));
		
		//foreach ordered
//		List<Integer> number0=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
//		System.out.println("Using forEach with parallel stream:");
//			number0.parallelStream().forEach(x->System.out.println(x));//foreach using
//			
//			System.out.println("Using forEachOrdered with parallel stream:");
//			number0.parallelStream().forEachOrdered(x->System.out.println(x));
		
		//filtering and collecting the elements
		
	List<String> strings=Arrays.asList("nilesh","jay","nakul");
//		System.out.println(
//				strings.stream()
//				.filter(x->x.length()>3)
//				.toList()
//				);
	
		//squaring and sorted ordered printing the result
//	List<Integer> sqaure=Arrays.asList(12,3,4,5);
//	
//	System.out.println(
//			sqaure.stream()
//			.map(x->x*x)
//			.sorted()
//			.toList()
//			);
//	
	
		//summing values
//		List<Integer> suming=Arrays.asList(1,2,3,4,5);
//		
//				Optional<Integer> res=suming.stream().reduce((x,y)->x+y);
//				System.out.println(res);
		
//		// Example: Counting Occurrences of a Character
		
//		String sen="Happy birthday chetan";
//		 //chars() is used as Arrays.stream do not take char array.
//		System.out.println(sen.chars().filter(x->x=='h').count());
		
		Stream<String> stream=strings.stream();
				stream.forEach(System.out::println);;
		
		
		
	}

}
