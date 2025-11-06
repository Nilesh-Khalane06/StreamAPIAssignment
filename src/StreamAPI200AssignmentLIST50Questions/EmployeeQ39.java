package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//39. Group a list of employees by department using Collectors.groupingBy() .

public class EmployeeQ39 {
	public static void main(String[] args) {
		
		List<Demo3> list=Arrays.asList(
				new Demo3("Nilesh", "IT"),
				new Demo3("Chetan", "ENG"),
				new Demo3("Nilesh", "IT"),
				new Demo3("Rohit", "MATHS")
				);
	
		Map<String, List<Demo3>> l=list.stream()
		.collect(Collectors.groupingBy(Demo3::getDepartMent));
		
		 l.forEach((x, y) -> {
	            System.out.println(x + " Department:");
	            y.forEach(e -> System.out.println("  - " + e.getName()));
	            System.out.println(); // for spacing
	        });
		
		
		
	}

}

class Demo3{
	String name;
	String departMent;
	public Demo3(String name, String departMent) {
		super();
		this.name = name;
		this.departMent = departMent;
	}
	@Override
	public String toString() {
		return "Demo3 [name=" + name + ", departMent=" + departMent + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartMent() {
		return departMent;
	}
	public void setDepartMent(String departMent) {
		this.departMent = departMent;
	}
	
}


