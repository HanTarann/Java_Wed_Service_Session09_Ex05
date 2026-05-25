package ra.edu.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderService {
    public void createOrder() {
        log.info("Bắt đầu tạo đơn hàng");
        throw new RuntimeException(
                "Đứt kết nối DB!"
        );
    }
}