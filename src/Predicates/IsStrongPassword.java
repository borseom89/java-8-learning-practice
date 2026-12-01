package Predicates;

import java.util.function.Predicate;

public class IsStrongPassword {
    static void main(String[] args) {
        Predicate<String> moreThanEight = x -> x.length() >= 8;
        Predicate<String> needOneCapital = x -> x.chars().anyMatch(Character::isUpperCase);
        Predicate<String> digitCheck = c -> c.chars().anyMatch(Character::isDigit);

        Predicate<String> IsStringPassword = moreThanEight.and(needOneCapital).and(digitCheck);
        System.out.println(IsStringPassword.test("Omisbest"));
    }
}
