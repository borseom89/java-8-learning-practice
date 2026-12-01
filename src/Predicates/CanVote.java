package Predicates;

import java.util.function.Predicate;
public class CanVote {

    static void main(String[] args) {
        Predicate<Integer> predicate = x -> x >= 18;
        System.out.println(predicate.test(18));
    }
}
