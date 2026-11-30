package Predicates;

import java.util.function.Predicate;

public class EvenAndOddPredicates {
    static void main(String[] args) {
        Predicate<Integer> predicate = x -> x % 2 == 0;
        if (predicate.test(1)) {
            System.out.println("True Its Even!");
        }
        else {
            System.out.println("False Its Odd!");
        }
    }
}
