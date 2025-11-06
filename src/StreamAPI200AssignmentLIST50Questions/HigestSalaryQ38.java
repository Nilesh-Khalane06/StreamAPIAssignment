package StreamAPI200AssignmentLIST50Questions;
//38. Given a list of Employee objects, find the employee with the highest salary.

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class HigestSalaryQ38 {
	public static void main(String[] args) {
		List<Demo2> list=Arrays.asList(
				new Demo2(1, "IT",500),
				new Demo2(2, "SCI",600),
				new Demo2(4, "SCI",300),
				new Demo2(3, "ENG",200)
				);
		
		list.stream()
				.max(Comparator.comparing(Demo2::getSalary))
				.ifPresent(System.out::println);
		
		
		
		
	}

}

class Demo2{
	int id;
	String name;
	double salary;
	public Demo2(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Demo [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
}
