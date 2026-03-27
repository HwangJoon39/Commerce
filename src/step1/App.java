package step1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {


        List<Product> products = new ArrayList<>();
        products.add(new Product("Galaxy S25", 1200000, "최신 안드로이드 스마트폰", 5));
        products.add(new Product("iphone 16", 1350000, "Apple의 최신 스마트폰", 10));
        products.add(new Product("MacBook Pro", 2400000, "M3칩셋이 탑재된 노트북", 15));
        products.add(new Product("AirPods Pro", 350000, "노이즈 캔슬링 무선 이어폰", 20));

        //프린트 출력
        Scanner sc = new Scanner(System.in);

        System.out.println("[ 실시간 커머스 플랫폼 - 전자제품 ] ");

        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);

            System.out.printf("%d. %-15s | %,d원 | %s\n", i + 1, p.getItem(), p.getPrice(), p.getDescription());
        }
        System.out.println("0. 종료             | 프로그램 종료");
        System.out.println("번호를 입력해주세요. (0 입력시 종료)");
        int num = sc.nextInt();

        if (num == 0) {
            System.out.println("커머스 플랫폼을 종료합니다.");

        }


    }
}