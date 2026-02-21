package lk.ijse.backend.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CustomerDto {
    @JsonProperty("customerId")
    private Long id;

    @JsonProperty("customerName")
    @NotBlank(message = "Customer ID is required")
    @Size(min = 3, max = 10, message = "Customer ID must be between 3 and 10 characters")
    private String name;

    @NotBlank(message = "Customer ID is required")
    @Pattern(regexp = "^\\d{10}$", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @NotBlank(message = "Customer ID is required")
    private String address;
}
