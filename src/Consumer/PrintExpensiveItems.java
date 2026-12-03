package Consumer;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class PrintExpensiveItems {
    static void main(String[] args) {
        Consumer<List<Integer>> consumer = x -> x.forEach(c -> {
            if (c > 100) {
                System.out.println(c);
            }
        });

        List<Integer> l = Arrays.asList(1,2,300,499);
    }
}
