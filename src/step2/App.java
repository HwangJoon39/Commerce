package step2;

import java.util.ArrayList;
import java.util.List;


public class App {
    public static void main(String[] args) {


        List<Product> products = new ArrayList<>();
        products.add(new Product("Galaxy S25", 1200000, "최신 안드로이드 스마트폰", 5));
        products.add(new Product("iphone 16", 1350000, "Apple의 최신 스마트폰", 10));
        products.add(new Product("MacBook Pro", 2400000, "M3칩셋이 탑재된 노트북", 15));
        products.add(new Product("AirPods Pro", 350000, "노이즈 캔슬링 무선 이어폰", 20));


        CommerceSystem manager = new CommerceSystem(products);

        manager.start();

    }
}