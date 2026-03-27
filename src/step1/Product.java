package step1;

public class Product {

    //속성
    private String item;
    private int price;
    private String description;
    private int stock;

    //생성자
    public Product(String item, int price, String description, int stock) {
        this.item = item;
        this.price = price;
        this.description = description;
        this.stock = stock;
    }


    //기능

    public int getStock() {
        return stock;
    }

    public String getDescription() {
        return description;
    }

    public int getPrice() {
        return price;
    }

    public String getItem() {
        return item;
    }
}

//public > Private 변경


