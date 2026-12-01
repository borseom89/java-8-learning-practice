package Predicates;

import java.util.function.Predicate;

public class IsLongWord {
    static void main(String[] args) {
        Predicate<String> predicate = x -> x.length() > 6;
        System.out.println(predicate.test("planets"));
    }
}
