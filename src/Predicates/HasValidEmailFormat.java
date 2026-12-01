package Predicates;

import java.util.function.Predicate;

public class HasValidEmailFormat {
    static void main(String[] args) {
        Predicate<String> predicate = x -> x.indexOf("@") > 0;
        Predicate<String> predicate1= x -> x.indexOf(".") > x.indexOf("@");

        Predicate<String> predicate2 = predicate.and(predicate1);

        System.out.println(predicate2.test("borseom.gamil@com"));
    }
}
