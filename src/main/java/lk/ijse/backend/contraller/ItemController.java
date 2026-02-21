package lk.ijse.backend.contraller;

import lk.ijse.backend.dto.ItemDto;
import lk.ijse.backend.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/items")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ItemController {

    private final ItemService itemService;

    @GetMapping
    public ResponseEntity<List<ItemDto>> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    @GetMapping("/{code}")
    public ResponseEntity<?> getItem(@PathVariable("code") String code) {
        ItemDto dto = itemService.getItemByCode(code);
        if (dto == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorMessage("Item not found"));
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<ItemDto> createItem(@RequestBody ItemDto dto) {
        itemService.createItem(dto);
        return new ResponseEntity<>(dto, HttpStatus.CREATED);
    }

    @PutMapping("/{code}")
    public ResponseEntity<?> updateItem(@PathVariable("code") String code, @RequestBody ItemDto dto) {
        itemService.updateItem(dto);
//        if (updated == null) return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorMessage("Item not found"));
        return ResponseEntity.ok(null);
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<?> deleteItem(@PathVariable("code") String code) {
        itemService.deleteItem(code);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    record ErrorMessage(String message) {}
}

