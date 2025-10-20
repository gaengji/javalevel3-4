package oop.ex;

public class ProductOrderMain {
    public static void main(String[] args) {


        ProductOrder[] products = new ProductOrder[3];

        for(int i=0;i<products.length;i++){
            products[i] = new ProductOrder();
        }

        products[0].model = "두부";
        products[0].pay = 2000;
        products[0].n = 2;

        products[1].model = "김치";
        products[1].pay = 5000;
        products[1].n = 1;

        products[2].model = "콜라";
        products[2].pay = 1500;
        products[2].n = 2;

        int sum = 0;

        for (ProductOrder p : products){
            System.out.println("상품명 :" + p.model + "가격: "
                    + p.pay + "수량: " + p.n);
            sum += p.pay;
        }
        System.out.println("총 결제 금액 : " + sum);



    }
}
/*
요구사항
1. ProductOrderMain 클래스 안에 main() 메서드를 포함하여 여러 상품의 주문정보를 배열로 관리하고
    그 정보들을 출력하고, 최종 결제 금액을 계산하여 출력하자

2. 입력값
두부, 2000, 2
김치, 5000, 1
콜라, 1500, 2

3. 출력에서
상품명: 두부, 가격 : 2000, 수량 : 2
상품명: 김치, 가격 : 5000, 수량 : 1
상품명: 콜라, 가격 : 1500, 수량 : 2
총 결제 금액: 12000
 */