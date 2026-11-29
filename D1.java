
import java.util.*;
import java.util.function.*;

class D1 {
    public static void main(String[] args) {

        List<Integer> attendance = Arrays.asList(95, 45, 80, 30, 100);

        Supplier<Integer> threshold = () -> 75;

        Predicate<Integer> eligible = a -> a >= threshold.get();

        Consumer<Integer> print = a -> System.out.println(a + "%");

        System.out.println("Minimum Attendance: " + threshold.get() + "%");
        System.out.println("Eligible Attendance Percentages:");

        attendance.stream()
                  .filter(eligible)
                  .forEach(print);
    }
}
