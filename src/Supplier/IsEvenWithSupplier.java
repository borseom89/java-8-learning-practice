package Supplier;

import java.util.function.Predicate;
import java.util.function.Supplier;

public class IsEvenWithSupplier {
    static void main(String[] args) {
        Predicate<Integer> predicate = x -> x % 2 == 0;
        Supplier<Integer> supplier = () -> 88;

        System.out.println(predicate.test(supplier.get()));
    }
}
