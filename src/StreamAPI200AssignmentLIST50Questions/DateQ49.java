package StreamAPI200AssignmentLIST50Questions;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
//49. Given a list of dates, find the latest and earliest dates using Stream API.

public class DateQ49 {
	public static void main(String[] args) {
		List<LocalDate> dates = Arrays.asList(LocalDate.of(2023, 11, 5), LocalDate.of(2024, 2, 10),
				LocalDate.of(2022, 7, 25), LocalDate.of(2023, 12, 31));

		Optional<LocalDate> l = dates.stream().max(LocalDate::compareTo);

		Optional<LocalDate> la = dates.stream().min(LocalDate::compareTo);

		l.ifPresent(date -> System.out.println("latest date: " + date));
		la.ifPresent(date -> System.out.println("earliar date: " + date));
	}

}
