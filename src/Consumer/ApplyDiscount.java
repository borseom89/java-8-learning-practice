package Consumer;

import java.util.function.Consumer;

public class ApplyDiscount {
    static void main(String[] args) {
        Consumer<Float> consumer = x -> System.out.println(x - (x * 0.1));
        consumer.accept(100f);

    }

}
