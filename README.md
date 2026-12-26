# Lịch Vạn Niên v2 (Android APK + Lịch Màn Hình Khóa)

## Tính năng nổi bật
- Lịch Âm Dương chuẩn Việt Nam (UTC+7), Can Chi, Giờ Hoàng Đạo.
- Quản lý & nhắc ngày kỷ niệm (đám giỗ, sinh nhật, kỷ niệm...) theo Âm/Dương lịch, tự động đếm ngược, lưu offline + sao lưu JSON.
- **Mới ở v2:** Tạo hình nền **Lịch Tháng Âm - Dương** đặt trực tiếp ra **Màn hình khóa** (có 4 giao diện, thanh trượt căn chỉnh né đồng hồ/vân tay, kèm danh sách sự kiện trong tháng).

## Cách build file `.apk` tự động bằng GitHub Actions
1. Giải nén file `.zip` này ra một thư mục (nhớ bật hiện file ẩn để không sót thư mục `.github`).
2. Tạo repo mới trên [GitHub](https://github.com) và upload toàn bộ file/thư mục lên (bao gồm `native/`, `www/`, `.github/`, `package.json`, `capacitor.config.json`).
3. Vào tab **Actions** -> đợi ~2-3 phút để **Build Android APK** hoàn tất (dấu tích xanh).
4. Kéo xuống mục **Artifacts** -> tải **`LichVanNien-APK-v2`** -> giải nén lấy `app-debug.apk` và cài lên điện thoại.
