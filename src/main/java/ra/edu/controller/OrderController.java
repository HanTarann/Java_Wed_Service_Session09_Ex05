package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.service.OrderService;

@RestController
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping("/orders")
    public String createOrder() {
        orderService.createOrder();
        return "\n" +
                "Tạo đơn hàng thành công! Vui lòng kiểm tra log để xem chi tiết.";
    }
}