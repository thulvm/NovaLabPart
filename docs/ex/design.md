# Thiết kế phần EX

## Bảng dữ liệu được cấp và chức năng dùng bảng
| Bảng | Cột | Khoá | Ghi chú |
|---|---|---|---|
| EX_Notes | noteId, projectId, userId, content, createdAt, updatedAt | noteId | content tối đa 200 ký tự |

## Sơ đồ trạng thái
Ghi chú không có trạng thái; chỉ có tạo, sửa, xoá.

## Bảng quyết định
| Chỗ chưa rõ | Em chọn | Lý do |
|---|---|---|
| Ai được sửa ghi chú | Chỉ người viết | Tránh sửa lời của người khác |
