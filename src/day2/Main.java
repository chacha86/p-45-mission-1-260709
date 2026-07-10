package day2;

import java.nio.file.FileSystemNotFoundException;

public class Main {
    public static void main(String[] args) {

int count = 5;
int order = 1;

for(int i = 1; i < 11; i++) {

    if(count>=order){
        System.out.println((i+"번 주문 성공, 남은 재고 : "+ (count-order)));
    }
    else
        System.out.println(i+"번 주문 실패, 재고 없음");

    count=count-order;
}
    }
}