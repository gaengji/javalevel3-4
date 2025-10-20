package poly.sort;

import java.util.Scanner;

public class SortTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //객체화 부분 작성1
        BubbleSort bubbleSort = new BubbleSort();
        HeapSort heapSort = new HeapSort();
        QuickSort quickSort = new QuickSort();

        int[] nums = new int[5];


        System.out.println("정렬 방식을 선택하세요");
        System.out.println("[1] : BubbleSort");
        System.out.println("[2] : HeapSort");
        System.out.println("[3] : QuickSort");

        int choice = sc.nextInt();

        //호출하는 부분작성2
        if (choice == 1){
            selectedSort(bubbleSort);
        } else if (choice == 2){
            selectedSort(heapSort);
        }else if (choice == 3){
            selectedSort(quickSort);
        }
    }

    private static void selectedSort(Sort sort){
        sort.ascending();
        sort.descending();
        sort.description();
    }
}
