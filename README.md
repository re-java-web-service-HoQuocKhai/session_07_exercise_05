Tầng Controller: Chỉ nhận Request, gọi Service và trả về kết quả. Không chứa bất kỳ logic kiểm tra dữ liệu nào.

Tầng AOP (Aspect): Là "trạm kiểm soát". Nó chặn các request trước khi vào Service để kiểm tra dữ liệu (số âm, độ dài ví) và kiểm tra nghiệp vụ (giới hạn 10,000 USD). Nếu vi phạm, nó ném ngoại lệ ngay tại đây.

Tầng Service: "Sạch tuyệt đối". Chỉ thực hiện duy nhất một việc: Cập nhật cơ sở dữ liệu.

Tầng Exception Handler: "Cổng tiếp nhận cuối cùng". Bắt mọi ngoại lệ từ AOP hay Service ném ra, format thành cấu trúc JSON chuẩn (message, code, timestamp) gửi về cho Client.

Tính mở rộng: Nếu sau này muốn thêm quy tắc chặn (ví dụ: cấm giao dịch vào cuối tuần), bạn chỉ cần thêm 1 method trong TransactionAspect mà không cần đụng vào TransactionService.

Tính ổn định: GlobalExceptionHandler đảm bảo Frontend luôn nhận được JSON ổn định, không bao giờ bị trả về trang lỗi 500 mặc định của trình duyệt.