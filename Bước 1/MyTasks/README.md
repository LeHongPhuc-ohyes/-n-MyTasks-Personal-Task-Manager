# MyTasks – Personal Task Manager

Ứng dụng Android quản lý công việc cá nhân, viết bằng Java và XML, lưu dữ liệu cục bộ bằng SQLite.

## Chức năng
- Thêm công việc, mô tả và ngày thực hiện.
- Hiển thị danh sách công việc.
- Chạm vào công việc để chỉnh sửa.
- Nhấn giữ công việc để xóa sau khi xác nhận.
- Đánh dấu hoàn thành bằng checkbox.
- Lọc tất cả / chưa xong / đã xong.
- Thống kê tổng số, chưa hoàn thành và đã hoàn thành.

## Công nghệ
- Java
- Android XML Views
- SQLiteOpenHelper
- Android Gradle Plugin 8.7.3
- Gradle 8.9 (Android Studio sẽ tải wrapper/Gradle phù hợp khi đồng bộ nếu cần)

## Mở dự án
1. Giải nén file ZIP.
2. Mở Android Studio.
3. Chọn **Open**.
4. Chọn thư mục `MyTasks` (thư mục chứa `settings.gradle`).
5. Chờ Gradle Sync hoàn tất.
6. Tạo Android Virtual Device trong Device Manager hoặc kết nối điện thoại Android.
7. Nhấn Run.

## Lưu ý
Dự án dùng compileSdk 35 và Java 17. Khi mở lần đầu, Android Studio có thể yêu cầu tải Android SDK Platform 35 và các thành phần Gradle cần thiết.
