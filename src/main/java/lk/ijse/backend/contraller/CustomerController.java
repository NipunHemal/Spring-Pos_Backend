package lk.ijse.backend.contraller;

import lk.ijse.backend.dto.CustomerDto;
import lk.ijse.backend.service.CustomerService;
import lk.ijse.backend.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping
    public ResponseEntity<ApiResponse> createCustomer(@RequestBody CustomerDto customerDto) {
        CustomerDto created = customerService.createCustomer(customerDto);
        return ResponseEntity.ok(new ApiResponse(200,"Customer Created" , created));
    }

    @GetMapping
    public ResponseEntity<List<CustomerDto>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomer(@PathVariable("id") String id) {
        CustomerDto dto = customerService.getCustomerById(id);
        if (dto == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorMessage("Customer not found"));
        return ResponseEntity.ok(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable("id") String id, @RequestBody CustomerDto dto) {
        CustomerDto updated = customerService.updateCustomer(dto);
        if (updated == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorMessage("Customer not found"));
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable("id") String id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    // simple error wrapper
    record ErrorMessage(String message) {}
}