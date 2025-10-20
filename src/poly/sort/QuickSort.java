package poly.sort;

public class QuickSort implements Sort{
    @Override
    public void ascending() {
        System.out.println("QuickSort ascending");
    }

    @Override
    public void descending() {
        System.out.println("QuickSort descending");
    }

    @Override
    public void description() {
        System.out.println("숫자를 정렬하는 알고리즘입니다\nQuickSort 입니다");
    }
}
