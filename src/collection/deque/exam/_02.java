package collection.deque.exam;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class _02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(solution(str));

    }
    private static String solution(String str){
        Deque<Character> stack = new ArrayDeque<>();
        for(Character x : str.toCharArray()){
            if(x == ')'){
                while(!stack.isEmpty()){
                    if(stack.pop() == '(') {
                        break;
                    }
                }
            }
            else{
                stack.push(x);
            }
        }

        StringBuilder result = new StringBuilder();
        for(Character x : stack){
            result.insert(0,x); // stack 안의 내용을 역순으로 저장
        }
        return result.toString();
    }
}
/*
괄호문자제거
입력된 문자열에서 소괄호( ) 사이에 존재하는 모든 문자를 제거하고 남은 문자만 출력하는 프로그램을 작성하시오.

입력예제
(A(BC)D)EF(G(H)(IJ)K)LM(N)

출력 예제
EFLM
 */