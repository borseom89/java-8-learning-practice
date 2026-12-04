package Supplier;

import java.util.function.Supplier;

public class ReturnHelloWorld {
    static void main(String[] args) {
        Supplier<String> stringSupplier = () -> "Hello World!";

        System.out.println(stringSupplier.get().toUpperCase());
    }
}
