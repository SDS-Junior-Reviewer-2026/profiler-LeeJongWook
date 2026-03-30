package org.example;

import java.util.ArrayList;
import java.util.Arrays;

public class QuickSort {
    // 더미 정렬 알고리즘
    private int changeCnt = 0;

    // selection sort 오름차순 예시코드
    public void quickSort(ArrayList<Integer> arr) {
        changeCnt = 0;
        for (int i = 0; i < arr.size(); i++) {
            for (int j = i + 1; j < arr.size(); j++) {
                if (arr.get(i) > arr.get(j)) {
                    changeCnt++;
                    int temp = arr.get(i);
                    arr.set(i, arr.get(j));
                    arr.set(j, temp);
                }
            }
        }
    }

    public int getChangeCnt() {
        return changeCnt;
    }

    public static void main(ArrayList<Integer> args) {
        QuickSort sort = new QuickSort();
        ArrayList<Integer> arr = new ArrayList<>(args);
        System.out.println("before sort" + arr);
        sort.quickSort(arr);
        System.out.println("change Count "+ sort.getChangeCnt());
        System.out.println(arr);
    }
}