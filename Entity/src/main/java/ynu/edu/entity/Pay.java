package ynu.edu.entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pay {
    private Integer orderId;
    private String goodsName;
    private Double price;
    private String payStatus;
}