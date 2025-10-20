package collection.array.exam;

import java.util.ArrayList;
import java.util.Scanner;

public class _01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] array = new int[N];

        for (int i = 0; i < N; i++) {
            array[i] = sc.nextInt();
        }

        for (int num : solution(N, array)) {
            System.out.print(num + " ");
        }

//        int temp = 0;
//
//        for (int i = 0; i < array.length; i++) {
//            if (array[i] >= temp) {
//                System.out.print(array[i] + " ");
//            }
//            temp = array[i];
//        }
    }

    private static ArrayList<Integer> solution(int n, int[] arr) {
        ArrayList<Integer> answer = new ArrayList<>();
        answer.add((arr[0]));

        for (int i = 1; i < n; i++) {
            if (arr[i] > arr[i-1]) {
                answer.add(arr[i]);
            }
        }

        return answer;
    }
}

/*
큰 수 출력하기
N(1<=N<=100)개의 정수를 입력 받아, 자신의 바로 앞 수보다 큰 수만 출력하는 프로그램을 작성하세요.
(첫 번째 수는 무조건 출력한다.)

입력 예제
6
7 3 9 5 6 12

출력 예제
7 9 6 12
 */