package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // TODO : Profiler 실행해보기
        Profiler profiler = new Profiler();
        ArrayList<Integer> input = new ArrayList<>(Arrays.asList(5,2,4,1,3,9));
        profiler.setData(input);

        profiler.addMethod("non existing sorting algorithm");
        profiler.addMethod("Selection Sort");
        profiler.addMethod("Bubble Sort");
        profiler.addMethod("Quick Sort");
        profiler.getMethods();
        profiler.showResult();
    }
}