Nhiệm vụ: Viết file design.md thiết kế các Endpoint sau (đảm bảo dùng danh từ số nhiều, đúng Method):

Lấy toàn bộ danh sách công việc, người dùng.
GET /api/v1/users
GET /api/v1/tasks

Tạo mới công việc, tạo mới người dùng.
POST /api/v1/users
POST /api/v1/tasks

Cập nhật trạng thái một công việc, cập nhật vai trò của người dùng.
PUT /api/v1/users/{id}
PUT /api/v1/tasks/{id}

Xóa một công việc, xóa một người dùng khỏi hệ thống.
DELETE /api/v1/users/{id}
DELETE /api/v1/tasks/{id}

Tìm các công việc có mức độ ưu tiên là "high".
GET /api/v1/tasks?priority=high

Tìm các công việc có độ ưu tiên là "high" và được giao cho người dùng với id là 1.
GET /api/v1/tasks?priority=high&userId=1

Liệt kê toàn bộ công việc của 1 người dùng.
GET /api/v1/users/{userId}/tasks

Gắn công việc cho người dùng.
POST /api/v1/task-assignments