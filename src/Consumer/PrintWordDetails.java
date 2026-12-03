package Consumer;

import java.util.function.Consumer;

public class PrintWordDetails {
    static void main(String[] args) {
        Consumer<String> consumer = s -> {
            System.out.println("NAME: "+s.toUpperCase());
            System.out.println("Lenght: "+s.length());
        };

        consumer.accept("om");
    }
}
