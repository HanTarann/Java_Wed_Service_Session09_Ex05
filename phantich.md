# Phân tích JSON Log và Text Log

## JSON Log vượt trội hơn Text Log vì:

- Dễ parse và phân tích tự động:
    - JSON có cấu trúc key-value rõ ràng.
    - Các hệ thống như ELK hoặc Datadog có thể tự động đọc:
        - level
        - timestamp
        - requestId
        - errorMessage
    - Hỗ trợ filter, search và thống kê nhanh.

- Hỗ trợ monitor và biểu đồ thời gian thực:
    - Có thể thống kê:
        - số lượng ERROR theo giờ
        - top API lỗi nhiều nhất
        - request nào bị lỗi liên tục
    - Dễ tích hợp dashboard monitor production.

---

## Vấn đề của Text Log

- Log text khó parse vì dữ liệu nằm lẫn trong chuỗi.
- Khó truy vết request giữa nhiều microservices.
- Một lỗi bị log nhiều lần gây spam log và khó đọc.