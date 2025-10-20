package collection.array;

public class MyArrayListV3Main {
    public static void main(String[] args) {
        MyArrayListV3 list = new MyArrayListV3();

        // 마지막에 추가 0(1)
        list.add("a");
        list.add("b");
        list.add("c");
        System.out.println(list);


        // 원하는 위치에 추가
        System.out.println("addList");
        list.add(3, "addLast"); //0(1)
        System.out.println(list);
        System.out.println("addFirst");
        list.add(0, "addFirst"); //0(n)
        System.out.println(list);

        // 삭제
        Object removed1 = list.remove(4);
        System.out.println("remove(4) = " + removed1); // 마지막 값 삭제 0(1)
        System.out.println(list);
        Object removed2 = list.remove(0);
        System.out.println("removed(0) = " + removed2); // 첫 번쨰 값 삭제 0(n)
        System.out.println(list);
    }
}

/*
    지금까지 우리가 만든 자료 구조를 배열 리스트(ArrayList)라 한다
    리스트(List) 자료 구조를 사용하는데, 내부의 데이터는 배열에 보관하는 것이다
    이런 배열 리스트는 다음과 같은 특징이 있다

    배열 리스트의 빅오(시간복잡도)
    1. 데이터 추가
        1) 마지막에 추가 : 0(1)
        2) 앞, 중간에 추가 : 0(n)
    2. 데이터 삭제
        1) 마지막에 삭제 : 0(1)
        2) 앞, 중간에 삭제 : 0(n)
    3. 인덱스 조회 : 0(1)
    4. 데이터 검색 : 0(n)

    배열리스트는 마지막에 데이터를 추가하거나 마지막에 있는 데이터를 삭제할 때 0(1)로 매우 빠르지만,
    중간에 데이터를 추가하거나 삭제하는 경우에는 0(n) 으로 느리다
    배열 리스트는 보통 데이터를 중간에 추가하고 삭제하는 변경 보다는, 데이터를 순서대로 입력하고 (데이터를 마지막에 추가)
    순서대로 출력하는 경우에 가장 효율적이다
 */
