package Consumer;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class PrintShoppingList {
    static void main(String[] args) {
        Consumer<List<String>> consumer = x -> x.forEach(x1 -> System.out.println(x1));
        List<String> list = Arrays.asList("Om","Ovi","Suraj");
        consumer.accept(list);

    }
}
