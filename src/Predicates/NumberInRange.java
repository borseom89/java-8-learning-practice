package Predicates;

import java.util.function.Predicate;

public class NumberInRange {
    static void main(String[] args) {
        Predicate<Integer> predicate = x -> x > 10 && x <= 20;

        System.out.println(predicate.test(12));
    }
}
