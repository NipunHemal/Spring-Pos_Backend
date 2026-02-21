package lk.ijse.backend.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrdersDto {
    @JsonProperty("orderId")
    private String id;

    @JsonProperty("orderDate")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @NotNull(message = "Order date is required")
    private LocalDate date;

    @NotNull(message = "sub total is required")
    private BigDecimal subTotal;


    private BigDecimal discount = BigDecimal.ZERO;

    @NotNull(message = "total is required")
    private BigDecimal total;

    // reference customer by id to avoid nested object graphs
    @NotNull(message = "customer id is required")
    private Long customerId;

    // order details as a list of DTOs
    private List<OrderDetailDto> orderDetails;
}

