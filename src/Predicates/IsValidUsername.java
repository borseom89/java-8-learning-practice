package Predicates;

import java.util.function.Predicate;

public class IsValidUsername {
    static void main(String[] args) {
        Predicate<String> predicate = x -> x.contains(" ");
        Predicate<String> predicate1 = x -> x.length() >= 4 && x.length() <= 12;

        Predicate<String> booleanPredicate = predicate.negate().and(predicate1);

        System.out.println(booleanPredicate.test("coder8"));
    }
}
