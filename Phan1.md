# Phần 1 - Phân tích logic

## 1. Sự khác biệt giữa CSRF trong ứng dụng Web truyền thống và REST API

### CSRF là gì?

CSRF (Cross-Site Request Forgery) là một kiểu tấn công lợi dụng việc trình duyệt tự động gửi cookie xác thực của người dùng tới server. Kẻ tấn công có thể lừa người dùng thực hiện các hành động ngoài ý muốn trên hệ thống mà họ đã đăng nhập.

---

## CSRF trong ứng dụng Web truyền thống (Session-Based)

Trong ứng dụng web truyền thống:

* Người dùng đăng nhập thông qua form login.
* Server tạo Session và lưu Session ID.
* Session ID được lưu trong Cookie của trình duyệt.
* Trình duyệt tự động gửi Cookie trong mỗi request tiếp theo.

Ví dụ:

```text
Cookie: JSESSIONID=abc123
```

Khi người dùng truy cập một website độc hại, website đó có thể gửi request tới hệ thống đang đăng nhập.

Ví dụ:

```http
POST /transfer-money
```

Do trình duyệt tự động gửi Cookie nên server có thể hiểu nhầm đây là request hợp lệ từ người dùng.

Để ngăn chặn điều này, Spring Security sử dụng CSRF Token để xác minh request thực sự được tạo từ ứng dụng hợp lệ.

---

## CSRF trong REST API (Stateless / Token-Based)

Trong REST API hiện đại:

* Không sử dụng Session.
* Không dựa vào Cookie xác thực.
* Client (Mobile App, SPA, React, Flutter...) thường sử dụng JWT hoặc Access Token.
* Token được gửi thủ công trong Header.

Ví dụ:

```http
Authorization: Bearer eyJhbGciOiJIUzI1Ni...
```

Trình duyệt không tự động gửi Authorization Header tới website khác.

Do đó kẻ tấn công không thể lợi dụng cơ chế tự động gửi Cookie như trong mô hình Session-Based.

Vì vậy các REST API sử dụng JWT hoặc Token-Based Authentication thường không cần cơ chế CSRF truyền thống.

---

## 2. Tại sao không nên vô hiệu hóa CSRF một cách mù quáng?

Việc tắt CSRF hoàn toàn có thể phù hợp với REST API Stateless, nhưng sẽ rất nguy hiểm nếu áp dụng cho các ứng dụng web truyền thống sử dụng Session và Cookie.

Ví dụ:

* Người dùng đăng nhập vào hệ thống ngân hàng.
* Session được lưu trong Cookie.
* CSRF bị tắt.

Kẻ tấn công có thể tạo một website giả chứa form:

```html
<form action="https://bank.com/transfer" method="POST">
    <input type="hidden" name="amount" value="10000000">
</form>
```

Khi người dùng truy cập website độc hại, trình duyệt sẽ tự động gửi Cookie xác thực đến hệ thống ngân hàng.

Nếu CSRF bị vô hiệu hóa, server không có cơ chế xác minh nguồn gốc request và có thể thực hiện giao dịch trái phép.

---

## Kết luận

* CSRF đặc biệt quan trọng đối với các ứng dụng Web sử dụng Session và Cookie.
* Đối với REST API Stateless sử dụng JWT hoặc Access Token trong Header, nguy cơ CSRF giảm đáng kể vì trình duyệt không tự động gửi Authorization Header.
* Chỉ nên vô hiệu hóa CSRF khi chắc chắn hệ thống đang sử dụng cơ chế xác thực Stateless.
* Với các ứng dụng cần tăng cường bảo mật, có thể sử dụng CookieCsrfTokenRepository để quản lý CSRF Token ngay cả trong môi trường API.
