package ynu.edu.entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

public class Order {
    private Integer orderId;
    private String goodsName;
    private Double price;
}
