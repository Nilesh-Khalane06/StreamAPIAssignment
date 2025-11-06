package StreamAPI200AssignmentLIST50Questions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

//40. Calculate the total salary expense per department using streams.

public class EmployeeQ40 {
	public static void main(String[] args) {
		
		List<Demo4> list=Arrays.asList(
				new Demo4("Nilesh", "IT", 4000),
				new Demo4("Gopal", "IT", 500),
				new Demo4("Rohit", "Maths",3300),
				new Demo4("Ajay", "Sci", 1000)
				);
		
		Map<String, Double> a=list.stream()
		.collect(Collectors.groupingBy(Demo4::getDepartment,Collectors.summingDouble(Demo4::getSalary)));
		
		a.forEach((dept,total)->
		System.out.println(dept+" : "+total));
		
		
		
	}

}

class Demo4{
	String name;
	String department;
	double salary;
	public Demo4(String name, String department, double salary) {
		super();
		this.name = name;
		this.department = department;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Demo4 [name=" + name + ", department=" + department + ", salary=" + salary + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	
}
