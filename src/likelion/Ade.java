package likelion;

public class Ade extends Beverage {

    private int sparkling;

    public Ade(String name, int price,
                       int stock, int sparkling) {
        super(name, price, stock);
        this.sparkling = sparkling;
    }

    @Override
    public void displayInfo() {
        System.out.println("이름: "   + getName());    // getter 사용
        System.out.println("가격: "   + getPrice() + "원");
        System.out.println("재고: "   + getStock() + "개");
        System.out.println("스파클링: " + sparkling + "mg");
    }
}