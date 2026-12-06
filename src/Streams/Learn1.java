package Streams;

import java.util.Arrays;

public class Learn1 {
    static void main(String[] args) {
        int[] array = {1,2,3,4,5,6,7,8,9};

        int sum = 0;
        for (int i:array) {
            if (i%2==0) {
                sum+=i;
            }
        }

        int sum1 = Arrays.stream(array).filter(x -> x % 2 == 0).sum();
        System.out.println(sum1);
    }
}
