package Predicates;
import java.util.function.Predicate;

public class HasRepeatedCharacter {
    static void main(String[] args) {
        Predicate<String> predicate = x -> x.contains(".");
        Predicate<String> predicate1 = x -> x.contains("/");

        Predicate<String> predicate2 = predicate.and(predicate1.negate());

        System.out.println(predicate2.test("docs/notes.txt"));
    }
}
