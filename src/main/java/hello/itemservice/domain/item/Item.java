package hello.itemservice.domain.item;

import lombok.Data;

@Data // 핵심 도메인 모델에 사용하기 위험(실제 서비스에서는 Getter, Setter 사용 권장)
public class Item {

    private Long id;
    private String itemName;
    private Integer price;
    private Integer quantity;

    // 기본 생성자
    public Item() {
    }

    public Item(String itemName, Integer price, Integer quantity) {
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }
}
