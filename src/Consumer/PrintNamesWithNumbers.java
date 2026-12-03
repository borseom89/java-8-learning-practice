package Consumer;

import java.util.List;
import java.util.function.Consumer;

public class PrintNamesWithNumbers {
    static void main(String[] args) {
        Consumer<List<String>> consumer = x -> {
            for (int i=0;i<x.size();i++) {
                System.out.println((i + 1)+". "+x.get(i));
            }
        };





    }
}
