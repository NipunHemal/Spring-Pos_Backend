package lk.ijse.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ItemDto {

    @JsonProperty("itemId")
    private Long id;

    @JsonProperty("itemCode")
    @NotBlank(message = "Item code is required")
    @Size(min = 3, max = 10, message = "Item code must be between 3 and 10 characters")
    private String code;

    @JsonProperty("itemName")
    @NotBlank(message = "Item name is required")
    private String name;

    private String description;

    @NotNull(message = "Item unit price is required")
    @Min(value = 0, message = "Item unit price must be greater than 0")
    private double unitPrice;

    @JsonProperty("quantityOnHand")
    @Min(value = 0, message = "Item quantity on hand must be greater than 0")
    private int qtyOnHand = 0;
}

