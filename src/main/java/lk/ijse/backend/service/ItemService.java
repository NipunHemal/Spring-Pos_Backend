package lk.ijse.backend.service;

import lk.ijse.backend.dto.ItemDto;

import java.util.List;

public interface ItemService {
    List<ItemDto> getAllItems();

    ItemDto getItemByCode(String code);

    void createItem(ItemDto dto);

    void updateItem(ItemDto dto);

    void deleteItem(String code);
}

