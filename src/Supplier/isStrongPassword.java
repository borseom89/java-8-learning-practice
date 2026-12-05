package Supplier;

import java.util.function.Predicate;
import java.util.function.Supplier;

public class isStrongPassword {
    static void main(String[] args) {
        Predicate<String> predicate = c -> c.contains("@");
        Predicate<String> predicate1 = x -> x.length() > 6;

        Supplier<String> stringSupplier = () -> "Om@@@@@@@@";

        Predicate<String> isStrong = predicate.and(predicate1);

        System.out.println(isStrong.test(stringSupplier.get()));

    }
}
