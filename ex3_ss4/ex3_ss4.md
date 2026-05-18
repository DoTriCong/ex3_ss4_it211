Phần 1 – Lý thuyết
## 1. Bảng so sánh tổng quan

| Tiêu chí | @PathVariable | @RequestParam |
| :--- | :--- | :--- |
| **Vị trí trên URL** | Nằm trực tiếp trong đường dẫn URL (Path) | Nằm sau dấu chấm hỏi `?` (Query String) |
| **Mục đích** | Định danh một tài nguyên (Resource) cụ thể | Lọc (Filter), tìm kiếm (Search), phân trang (Paging) |
| **Tính bắt buộc** | Mặc định là **Bắt buộc** (`required=true`) | Có thể tùy chọn (**Optional**) bằng cách set `required=false` hoặc kèm `defaultValue` |
| **Ví dụ URL** | `/movies/M001` | `/movies?genre=Action` |
1. Tình huống nào dùng @PathVariable?
   Xem chi tiết phim

Request:

GET /api/v1/movies/M001

Dùng:

@PathVariable

Vì:

M001 là ID của tài nguyên cụ thể
dùng để xác định chính xác một movie
2. Tình huống nào dùng @RequestParam?
   Lọc theo thể loại

Request:

GET /api/v1/movies?genre=Sci-Fi

Dùng:

@RequestParam

Vì:

genre chỉ là điều kiện lọc
không phải định danh tài nguyên
3. Tại sao không hoán đổi cho nhau?
   Sai khi dùng @RequestParam cho ID

Ví dụ:

GET /movies?id=M001

vẫn chạy được nhưng:

không RESTful
URL không rõ tài nguyên chính
Sai khi dùng @PathVariable cho filter

Ví dụ:

GET /movies/Sci-Fi

Spring sẽ hiểu:

Sci-Fi là ID movie
không phải điều kiện tìm kiếm
4. Thiết kế RESTful chuẩn hơn
   Chi tiết tài nguyên
   GET /api/v1/movies/M001
   Tìm kiếm / lọc
   GET /api/v1/movies?genre=Sci-Fi

Đây là cách thiết kế RESTful phổ biến và chuẩn nhất.