package extends1.ex;

public class Item {
    private String name;
    private int price;

    // 생성자: 파라미터 이름 수정 및 this.price에 할당
    public Item(String name, int price) {
        this.name = name;
        this.price = price;
    }

    // 생성자 밖에 메서드 정의
    public int getPrice() {
        return price;
    }

    public void print() {
        System.out.println("이름 : " + name + " 가격 : " + price);
    }
}
