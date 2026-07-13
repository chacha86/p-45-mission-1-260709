package myJava.example.report;

public class Main {
    public static void main(String[] args){
        int a = 0;
        int b = 5;
        while(a < 10){
            a++;
            if(b > 0){
                b--;
                System.out.println(a + "번 주문 성공, 남은 재고: " + b);
            }else {
                System.out.println(a + "번 주문 실패, 재고없음");
            }
        }
    }
}
