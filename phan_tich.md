# Phần 1 – Phân tích logic
Cơ chế hiện tại trong RefreshTokenService/Repository (giả định):
createRefreshToken(userId) sinh ra một Refresh Token và lưu vào DB.
logout(userId, token) chỉ xóa đúng Refresh Token đó.
validate(token) kiểm tra token còn hạn hay không.

# Hạn chế:
Không gắn với thiết bị: Refresh Token không có thông tin deviceId, nên không thể phân biệt token nào thuộc thiết bị nào.
Đăng xuất không đồng bộ: Khi logout trên một thiết bị, các thiết bị khác vẫn giữ phiên hoạt động.
Không có cơ chế dọn dẹp tự động: Token hết hạn vẫn tồn tại trong DB, gây lãng phí tài nguyên và tiềm ẩn rủi ro.
Thiếu tùy chọn cho người dùng: Người dùng không thể chọn “logout tất cả thiết bị” mà chỉ logout phiên hiện tại.

# Hậu quả:
Nếu thiết bị bị mất hoặc bị đánh cắp, attacker vẫn có thể dùng Refresh Token để xin Access Token mới.
DB phình to theo thời gian, giảm hiệu suất truy vấn.
Người dùng không kiểm soát được toàn bộ phiên đăng nhập của mình.

# Đề xuất cải tiến:
Thêm trường deviceId trong entity RefreshToken để định danh duy nhất mỗi thiết bị/phiên.
Logout linh hoạt:
/logout -> chỉ vô hiệu hóa token của thiết bị hiện tại (dựa trên deviceId).
/logoutAllDevices -> xóa toàn bộ Refresh Token của user.
Cơ chế dọn dẹp tự động: Service chạy định kỳ xóa token hết hạn.
Quản lý tập trung: Repository có thêm phương thức deleteByUserId(userId) và deleteByUserIdAndDeviceId(userId, deviceId).