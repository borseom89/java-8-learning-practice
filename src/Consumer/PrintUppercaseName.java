package Consumer;

import java.util.function.Consumer;

public class PrintUppercaseName {
    static void main(String[] args) {
        Consumer<String> stringConsumer = x -> System.out.println(x.toUpperCase());

        stringConsumer.accept("om borse");
    }
}
