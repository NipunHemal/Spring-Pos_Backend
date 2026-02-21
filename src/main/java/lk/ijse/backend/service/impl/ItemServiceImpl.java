package lk.ijse.backend.service.impl;

import lk.ijse.backend.dto.ItemDto;
import lk.ijse.backend.entity.Item;
import lk.ijse.backend.repo.ItemRepo;
import lk.ijse.backend.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ItemServiceImpl implements ItemService {

    private final ItemRepo itemRepo;
    private final ModelMapper modelMapper;

    @Override
    public List<ItemDto> getAllItems() {
        return itemRepo.findAll().stream()
                .map(i -> modelMapper.map(i, ItemDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public ItemDto getItemByCode(String code) {
        Optional<Item> opt = itemRepo.findById(code);
        return opt.map(i -> modelMapper.map(i, ItemDto.class)).orElse(null);
    }

    @Override
    public void createItem(ItemDto dto) {
        itemRepo.save(modelMapper.map(dto, Item.class));
    }

    @Override
    public void deleteItem(String code) {
        itemRepo.deleteById(code);
    }

    @Override
    public void updateItem(ItemDto dto) {
        itemRepo.save(modelMapper.map(dto, Item.class));
    }
}

