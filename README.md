Kịch bản lỗi
LazyInitializationException:
Xảy ra khi bạn truy cập vào danh sách chi tiết thuốc (details) sau khi Session đã đóng. Vì FetchType.LAZY chỉ load dữ liệu khi cần, nếu Session không còn mở thì Hibernate không thể truy vấn DB để lấy dữ liệu, dẫn đến lỗi.

Cách khắc phục:

Mở rộng phạm vi Session (Open Session in View pattern): giữ Session mở đến khi view render xong.

Dùng fetch join trong HQL: truy vấn kèm theo chi tiết ngay từ đầu.
Chuyển sang DTO: map dữ liệu cần thiết vào DTO trước khi Session đóng.