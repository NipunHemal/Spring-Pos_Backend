package lk.ijse.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderDetailDto {
    @JsonProperty("orderDetailId")
    private Long id;

    private Long itemId;

    @NotNull(message = "Quantity is required")
    private int quantity;

    @NotNull(message = "Unit price is required")
    private double unitPrice;
    // Represent item and order with their ids to avoid deep cycles in DTOs

    @NotBlank(message = "Item code is required")
    private String itemCode;

    @NotBlank(message = "Order id is required")
    private Long orderId;
}

