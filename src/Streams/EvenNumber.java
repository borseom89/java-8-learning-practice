package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.Arrays.stream;

public class EvenNumber {
    static void main(String[] args) {
        int[] array = {1,2,3,4,5};
        List<Integer> list = stream(array).filter(x -> x % 2==0).boxed().collect(Collectors.toList());
        System.out.println(list.toString());
    }
}
