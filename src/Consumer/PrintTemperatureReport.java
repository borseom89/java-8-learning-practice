package Consumer;

import java.util.function.Consumer;

public class PrintTemperatureReport {
    static void main(String[] args) {
        Consumer<Float> consumer = s -> System.out.println(s * (9f/5f) + 32f + "F");
        consumer.accept(25f);
    }
}
