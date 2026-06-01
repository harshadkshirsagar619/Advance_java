package CollectionExample;

import java.time.LocalDate;
import java.time.LocalTime;

public class DateAndTimeApi {
    public static void main(String[] args) {
        // LocalDate ,LocalTime, LocalDateTime, ZonedDateTime, Duration

        LocalDate localDate = LocalDate.now();
        System.out.println("Current Date : "+localDate);

        LocalTime localTime = LocalTime.now();
        System.out.println("Current Time : "+localTime);

        LocalDate date = LocalDate.now();
        LocalDate future = date.plusDays(10);
        System.out.println("Date + 10 : "+future);
    }
}
