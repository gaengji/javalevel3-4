package collection.link.exam;

import java.util.LinkedList;
import java.util.Scanner;

public class _04 {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            list.add(sc.next());
        }

        LinkedList<String> list1 = new LinkedList<>();

        for (int i=0; i<list.size(); i++) {
            if (i%2==0) list1.add(0, list.get(i));
            else list1.add(list.get(i));
        }

        System.out.println(list1);
    }
}
/*
연결 리스트 내 값들을 앞뒤로 대칭정렬
- 문자열 리스트가 주어졌을 때, 이를 앞에서부터 하나씩 꺼내 양쪽 끝에 번갈아가며 추가하여 대칭 구조로 만드시오
 즉,
 첫번쨰값 -> 앞에 추가
 두번째값 -> 뒤에 추가
 세번쨰값 -> 앞에 추가
 네번쨰값 -> 뒤에 추가
 ... 반복

 입력 예시
 5
 A B C D E

 출력 예시
 [E, C, A, B, D]
 */