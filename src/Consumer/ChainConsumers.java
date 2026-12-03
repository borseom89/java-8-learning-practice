package Consumer;

import java.util.function.Consumer;

public class ChainConsumers {
    static void main(String[] args) {
        Consumer<String> upper = c -> System.out.println(c.toUpperCase());
        Consumer<String> len = c -> System.out.println(c.length());

        upper.andThen(len).accept("JAVA");
    }
}
