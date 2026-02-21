package lk.ijse.backend.contraller;

import lk.ijse.backend.dto.OrdersDto;
import lk.ijse.backend.service.OrdersService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class OrdersController {

    private final OrdersService ordersService;

    @GetMapping
    public ResponseEntity<List<OrdersDto>> getAllOrders() {
        return ResponseEntity.ok(ordersService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable("id") String id) {
        OrdersDto dto = ordersService.getOrderById(id);
        if (dto == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorMessage("Order not found"));
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<?> placeOrder(@RequestBody OrdersDto dto) {
        try {
            OrdersDto placed = ordersService.placeOrder(dto);
            if (placed == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorMessage("Customer ID and order details are required or validation failed"));
            return ResponseEntity.status(HttpStatus.CREATED).body(placed);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorMessage("Customer ID and order details are required or validation failed"));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateOrderStatus(@PathVariable("id") String id, @RequestBody Map<String, String> body) {
        String status = body != null ? body.get("status") : null;
        if (status == null) return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorMessage("Status is required"));
        OrdersDto updated = ordersService.updateOrderStatus(id, status);
        if (updated == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorMessage("Order not found"));
        return ResponseEntity.ok(Map.of("orderId", updated.getId(), "status", status, "message", "Order updated successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable("id") String id) {
        OrdersDto existing = ordersService.getOrderById(id);
        if (existing == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorMessage("Order not found"));
        ordersService.deleteOrder(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    record ErrorMessage(String message) {}
}

