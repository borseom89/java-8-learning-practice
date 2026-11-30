package Predicates;

import java.util.function.Predicate;

public class NumberIsPositive {
    Predicate<Integer> predicate = x -> x > 0;

    public void main(String[] args) {
        System.out.println(predicate.test(-3));

    }
}
