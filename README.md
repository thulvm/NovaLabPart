# Nova LAB: repo mẫu cho Assignment Final Project PRJ301

Mỗi sinh viên tạo một repo riêng từ repo mẫu này và làm phần của mình trong đó.

## Ngày 1
1. Bấm **Use this template**, đặt tên `prj301-<mã phần>-<MSSV>` (ví dụ `prj301-tb2-SE180123`), chọn **Private**.
2. Vào Settings, Collaborators, mời tài khoản `thulvm`.
3. Lấy repo về máy: GitHub Desktop, File, Clone repository (hoặc NetBeans 13: Team, Git, Clone).
4. Sửa `part.properties`: `code` là mã phần viết thường, `studentId` là MSSV của em.
5. SSMS: chạy `sql/000_core_create.sql`, rồi `sql/ex_create.sql`, `sql/ex_demo.sql`.
6. NetBeans 13: Open Project, Clean and Build, Run (JDK 8, Tomcat 9). Đăng nhập admin, lec01, s01, s02, s05; mật khẩu 123.
7. Chép 4 file trong `docs/ex/` sang `docs/<mã phần>/` và bắt đầu ghi `daily.md`.

## Phần của em nằm ở đâu (ví dụ phần TB2)
| Thứ | Vị trí |
|---|---|
| Java | `src/java/lab/tb2/` (controller, dao, dto, service) |
| JSP | `web/tb2/` |
| Route | `web/WEB-INF/routes/tb2.properties` (action `tb2.Borrow` ứng với khoá `Borrow`) |
| Menu | `web/WEB-INF/modules/tb2.properties` |
| SQL | `sql/tb2_create.sql` (cơ sở dữ liệu được cấp sẵn, không đổi tên bảng và cột), `sql/tb2_demo.sql` |
| Tài liệu | `docs/tb2/`: design.md, edge-cases.md, ai-log.md, daily.md |

Phần mẫu `ex` (ghi chú dự án) có đủ Thêm, Xem có tìm kiếm và phân trang, Sửa, Xoá trên một bảng: `lab.ex.controller.NoteController`, `lab.ex.dao.NoteDAO`, `web/ex/list.jsp`. Bài của em cần CRUD trên hai bảng có quan hệ, theo tài liệu phần em đã nhận.

## Mỗi ngày
- Commit và đẩy lên nhánh `main` của repo mình, ít nhất một commit có ý nghĩa mỗi ngày.
- Trước 22:00: thêm mục `## Ngày N (dd/mm)` vào `docs/<mã>/daily.md` (hôm nay, ngày mai, đang vướng).
- Mở tab Actions xem ba kiểm tra tự động: quy tắc, biên dịch JDK 8, chạy SQL trên SQL Server. Đỏ thì sửa trong ngày.

## Các mốc
Ngày 1 là 04/12. Ngày chấm là 14/12: code tại lớp và vấn đáp.

| Mốc | Hạn | Trên repo phải có |
|---|---|---|
| 1 | 23:59 của Ngày 2 | `sql/<mã>_create.sql` (file SQL được cấp, chép nguyên văn), `docs/<mã>/design.md` |
| 2 | 23:59 của Ngày 4 | CRUD hai bảng chạy được |
| 3 | 22:00 của Ngày 10 | Bản cuối, ba kiểm tra xanh |

## Quy tắc
- Không sửa phần lõi: `lab.core`, `web/core`, `login.jsp`, `css`, `tools`, `.github`, phần mẫu `ex`.
- SQL luôn dùng PreparedStatement; kết nối chỉ qua `lab.core.util.DBUtil`; không thêm thư viện.
- Dịch vụ ngoài phần của em: tự khai báo interface trong `lab.<mã>.service` và viết lớp giả, theo mẫu `lab.ex.mock.MockProjectService`.
- Không gửi email; dùng `NotificationService`.
- Tự kiểm tra trước khi đẩy: `python3 tools/check_rules.py`.
