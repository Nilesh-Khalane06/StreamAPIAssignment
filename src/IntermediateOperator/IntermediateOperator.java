package IntermediateOperator;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class IntermediateOperator {
	public static void main(String[] args) {
		
		//1.filter
//		List<String> list=Arrays.asList("Akshit","Ram","Sham","Ram");
		
//		Stream<String> stream=list.stream().filter(x->x.startsWith("R"));
//		
//		Long a=list.stream().filter(x->x.startsWith("R")).count();
//		System.out.println(a);
//		
		//2.Map
		List<String> list=Arrays.asList("Akshit","Ram","Sham","Ram");
		
		//apllied the condition
//		Stream<String> stringStream =list.stream()
//				.map(x->x.toUpperCase());
//		
//		//now consume the result in Stream using the terminal op
//		stringStream.forEach(x->System.out.println(x));
//				
		
		//3.sorted Stream
	//	Stream<String> sortedStream=list.stream().sorted();
//		sortedStream.forEach(x->System.out.println(x));
		
//		
//		Stream<String> sortedStreamUsingComparator=list.stream().sorted((a, b)->a.length()-b.length());
//		sortedStreamUsingComparator.forEach(x->System.out.println(x));
		
		
		//4.distinct
		
		//System.out.println(list.stream().filter(x->x.startsWith("R")).distinct().count());
		
		//5.limit
		//6.skip
//		System.out.println(Stream.iterate(1, x->x+1).skip(10).limit(100).count());
		
		//7.peek
		//Stream.iterate(1, x->x+1).skip(10).limit(100).peek(System.out::println).count();
		
		//flateMap
		
//		List<List<String>> listofLists=Arrays.asList(
//				Arrays.asList("apple","banana"),
//				Arrays.asList("orange","kiwi"),
//				Arrays.asList("pear","grape"));
//		//System.out.println(listofLists.get(1).get(1));//->orange,kiwi ->kiwi(0)
//		
//		System.out.println(listofLists.stream()
//				.flatMap(x->x.stream()).map(String::toUpperCase)
//						.toList());
		
//		List<String> sentence=Arrays.asList(
//				"Hello World",
//				" Java stream are powefull",
//				"flatMap is useful"
//				);
//		System.out.println(sentence.stream()
//				.flatMap(x->Arrays.stream(x.split(" ")))
//				.map(String::toUpperCase)
//				.toList()
//				);
		
		
	}

}
