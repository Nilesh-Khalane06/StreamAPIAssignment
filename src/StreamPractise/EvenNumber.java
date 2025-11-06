package StreamPractise;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;

public class EvenNumber {
	public static void main(String[] args) {

//		List<Integer> l=Arrays.asList(1,2,3,4,5,6);
//		
//		//count the even numbers
//		Long a=l.stream()
//		.filter(x->x%2==0)
//		.count();
//		System.out.println("Count is: "+a);
//		
//		//creating stream
////		//1.from collections
//	List<Integer> list=Arrays.asList(1,2,3,4,5);
////	Stream<Integer> stream=list.stream();
//	
//	list.stream().filter(x -> x % 2 == 0).forEach(x -> System.out.println(x));
//	
//				.filter(x->x>3);
//		
//				stream.forEach(x->System.out.println(x));
//		
//		//3.from array
		String[] array = { "Nil", "chetu", "Gopi" };

		Stream<String> s = Arrays.stream(array);
		s.filter(x -> x.startsWith("c")).forEach(System.out::println);

		

//		//4using stream.of
//		Stream<String> stream2=Stream.of("a","b");
//		Stream<String> filtered=stream2.filter(x->x.startsWith("a"));//stream is stored into new Variable
//		filtered.forEach(x->System.out.println(x));

//		//5.infinite stream
//		Stream<String> stream3=Stream.generate(()->"Nilesh");
//		stream3.limit(5)
//		.forEach(x->System.out.println(x));

//		//6.stream.interate
//		Stream<Integer>stream4=Stream.iterate(1,x->x+2).limit(10);
//		stream4.forEach(x->System.out.println(x));

	}

}
