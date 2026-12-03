package Consumer;

import java.util.Arrays;
import java.util.function.Consumer;

public class PrintInitials {
    static void main(String[] args) {
        Consumer<String> consumer = x -> Arrays.stream(x.split(" ")).toList().forEach(a -> {
            System.out.print(a.charAt(0)+".") ;
        });
        consumer.accept("Om Borse");
    }
}
