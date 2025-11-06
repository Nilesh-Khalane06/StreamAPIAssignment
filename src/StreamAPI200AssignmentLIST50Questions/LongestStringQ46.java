package StreamAPI200AssignmentLIST50Questions;
//46. Find the longest string in a list using Stream API.

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LongestStringQ46 {
	public static void main(String[] args) {
		List<String> list = Arrays.asList("Papaya", "Cherry", "Kiwi", "Papaya", "Apple", "Kiwi", "Orange");
		 
		String s= list.stream()
		 .max(Comparator.comparing(String::length))
		 .get();
		
		System.out.println("Longest: "+s);
	}

}

//Another way
//package StreamAPI200AssignmentLIST50Questions;
////46. Find the longest string(s) in a list using Stream API.
//
//import java.util.Arrays;
//import java.util.Comparator;
//import java.util.List;
//import java.util.stream.Collectors;
//
//public class LongestStringQ46 {
//  public static void main(String[] args) {
//      List<String> list = Arrays.asList("Papaya", "Cherry", "Banana", "Kiwi", "Orange", "Mango");
//
//      // Step 1: Find the maximum string length
//      int maxLength = list.stream()
//              .mapToInt(String::length)
//              .max()
//              .orElse(0);
//
//      // Step 2: Get all strings that have that maximum length
//      List<String> longestStrings = list.stream()
//              .filter(s -> s.length() == maxLength)
//              .collect(Collectors.toList());
//
//      System.out.println("Longest length: " + maxLength);
//      System.out.println("Longest strings: " + longestStrings);
//  }
//}

