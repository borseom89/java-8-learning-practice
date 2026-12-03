package Consumer;

import java.util.function.Consumer;

public class PrintName {
    static void main(String[] args) {
        Consumer<String> consumer = c -> System.out.println(c + " Hello!");

        consumer.accept("Om");
    }
}
