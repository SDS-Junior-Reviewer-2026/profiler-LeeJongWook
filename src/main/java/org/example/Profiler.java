package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class Profiler {
    private final ArrayList<String> methodList = new ArrayList<>(Arrays.asList("Bubble Sort", "Quick Sort", "Selection Sort"));
    private ArrayList<Integer> input_list;
    private ArrayList<String> methods = new ArrayList<>();

    public void setData(ArrayList<Integer> input_list) {
        // 정렬할 데이터 입력 받기
        this.input_list = input_list;
    }
    public void getAllMethods(){
        System.out.println(methodList);
    }
    public void getMethods() {
        //현재 추가 되어있는 정렬 함수들 출력
        System.out.println(methods);
    }

    public void addMethod(String method) {
        if (!methodList.contains(method)) {
            System.out.println("method must be in" + methodList);
        } else if (methods.contains(method)) {
            System.out.println("method already exists");
        } else {
            methods.add(method);
        }
    }

    public void removeMethod(String method) {
        if (!methodList.contains(method)) {
            System.out.println("method must be in" + methodList);
        } else if (!methods.contains(method)) {
            System.out.println("method does not exists");
        } else {
            methods.remove(method);
        }
    }

    public void showResult() {
        for (String method : methods) {
            switch (method) {
                case "Bubble Sort":
                    SelectionSort.main(input_list);
                    break;
                case "Quick Sort":
                    QuickSort.main(input_list);
                    break;
                case "Selection Sort":
                    SelectionSort.main(input_list);
                    break;
            }
        }
    }
}