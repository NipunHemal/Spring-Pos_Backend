package lk.ijse.backend.service.impl;

import lk.ijse.backend.dto.OrderDetailDto;
import lk.ijse.backend.dto.OrdersDto;
import lk.ijse.backend.entity.Item;
import lk.ijse.backend.entity.OrderDetail;
import lk.ijse.backend.entity.Orders;
import lk.ijse.backend.entity.Customer;
import lk.ijse.backend.repo.ItemRepo;
import lk.ijse.backend.repo.OrderDetailRepo;
import lk.ijse.backend.repo.OrdersRepo;
import lk.ijse.backend.repo.CustomerRepo;
import lk.ijse.backend.service.OrdersService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrdersServiceImpl implements OrdersService {

    private final OrdersRepo ordersRepo;
    private final OrderDetailRepo orderDetailRepo;
    private final CustomerRepo customerRepo;
    private final ItemRepo itemRepo;
    private final ModelMapper modelMapper;

    @Override
    public List<OrdersDto> getAllOrders() {
        return ordersRepo.findAll().stream().map(i -> modelMapper.map(i, OrdersDto.class)).collect(Collectors.toList());
    }

    @Override
    public OrdersDto getOrderById(String id) {
        Optional<Orders> opt = ordersRepo.findById(id);
        return opt.map(i -> modelMapper.map(i, OrdersDto.class)).orElse(null);
    }

    @Override
    @Transactional
    public OrdersDto placeOrder(OrdersDto dto) {
        Optional<Customer> custOpt = customerRepo.findById(dto.getCustomerId().toString());
        if (custOpt.isEmpty()) return null;

        // validate items and quantities
        for (OrderDetailDto od : dto.getOrderDetails()) {
            Optional<Item> itemOpt = itemRepo.findById(od.getItemId().toString());
            if (itemOpt.isEmpty()) return null; // item not found
            Item item = itemOpt.get();
            if (item.getQtyOnHand() < od.getQuantity()) {
                return null; // insufficient quantity
            }
        }

        // calculate totals based on supplied order details (or compute)
        BigDecimal subTotal = BigDecimal.ZERO;
        for (OrderDetailDto od : dto.getOrderDetails()) {
            BigDecimal line = BigDecimal.valueOf(od.getUnitPrice()).multiply(BigDecimal.valueOf(od.getQuantity()));
            subTotal = subTotal.add(line);
        }
        BigDecimal discount = dto.getDiscount() != null ? dto.getDiscount() : BigDecimal.ZERO;
        BigDecimal total = subTotal.subtract(discount);

        // create order entity
        String orderId = dto.getId() != null ? dto.getId() : "ORD-" + UUID.randomUUID().toString();
        LocalDate date = dto.getDate() != null ? dto.getDate() : LocalDate.now();
        Orders orders = modelMapper.map(dto, Orders.class);

        Orders savedOrder = ordersRepo.save(orders);

        // create and save order details, and update item quantities
        List<OrderDetail> details = dto.getOrderDetails().stream().map(od -> {
            Item item = itemRepo.findById(od.getItemId().toString()).get();
            OrderDetail detail = new OrderDetail();
            detail.setQuantity(od.getQuantity());
            detail.setUnitPrice(od.getUnitPrice());
            detail.setItem(item);
            detail.setOrders(savedOrder);

            // decrement item qty
            item.setQtyOnHand(item.getQtyOnHand() - od.getQuantity());
            itemRepo.save(item);

            return detail;
        }).collect(Collectors.toList());

        List<OrderDetail> savedDetails = orderDetailRepo.saveAll(details);

        // attach details and update order
        savedOrder.setOrderDetails(savedDetails);
        ordersRepo.save(savedOrder);

        return toDto(savedOrder);
    }

    @Override
    @Transactional
    public OrdersDto updateOrderStatus(String id, String status) {
        // Orders entity doesn't have a status field in the current model.
        // We'll simply return the existing order if present. To support status changes
        // add a status column to Orders entity and persist it here.
        Optional<Orders> opt = ordersRepo.findById(id);
        return opt.map(this::toDto).orElse(null);
    }

    @Override
    @Transactional
    public void deleteOrder(String id) {
        ordersRepo.deleteById(id);
    }

    private OrdersDto toDto(Orders orders) {
        OrdersDto dto = new OrdersDto();
        dto.setId(orders.getId().toString());
        dto.setDate(orders.getDate());
        dto.setSubTotal(orders.getSubTotal());
        dto.setDiscount(orders.getDiscount());
        dto.setTotal(orders.getTotal());
        dto.setCustomerId(orders.getCustomer() != null ? orders.getCustomer().getId() : null);
        if (orders.getOrderDetails() != null) {
            List<OrderDetailDto> details = orders.getOrderDetails().stream().map(d -> {
                OrderDetailDto odd = new OrderDetailDto();
                odd.setId(d.getId());
                odd.setQuantity(d.getQuantity());
                odd.setUnitPrice(d.getUnitPrice());
                odd.setItemCode(d.getItem() != null ? d.getItem().getCode() : null);
                odd.setOrderId(d.getOrders() != null ? d.getOrders().getId() : null);
                return odd;
            }).collect(Collectors.toList());
            dto.setOrderDetails(details);
        }
        return dto;
    }
}

