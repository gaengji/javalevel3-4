package collection.link.exam;

import java.util.LinkedList;
import java.util.Scanner;

public class _01 {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
            System.out.println(list);
        }

        int max = list.get(0);
        int index = 0;

        for (int i=1; i<list.size(); i++) {
            if (list.get(i) > max) {
                max = list.get(i);
                index = i;
            }
        }

        System.out.println("최대값 : " + max + ", index : " + index);
    }
}
/*
1. 연결 리스트에서 최대값과 잍덱스 찾기
정수의 갯수와 정수들을 입력 받은 후 그 중 가장 큰 값과 그 인덱스를 출력하시요

입력 예제
5
5 17 9 24 12

출력 예제
최대값 : 24, 인덱스 : 3
 */
