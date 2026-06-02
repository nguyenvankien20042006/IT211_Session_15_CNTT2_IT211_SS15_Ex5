# Bài 5 - Xây dựng Auth API: Đăng ký & Đăng nhập JSON

## Phần 1 - Phân tích logic

### 1. Vai trò của @RestController

`@RestController` là annotation dùng để xây dựng RESTful API trong Spring Boot.

Thực chất nó là sự kết hợp của:

```java
@Controller
@ResponseBody
```

Khi một phương thức trong RestController trả về đối tượng Java, Spring Boot sẽ tự động chuyển đổi đối tượng đó thành JSON.

Ví dụ:

```java
@RestController
public class UserController {

    @GetMapping("/user")
    public User getUser() {
        return new User("admin");
    }
}
```

Kết quả trả về:

```json
{
  "username": "admin"
}
```

Điều này rất phù hợp với Mobile App, React, Angular hoặc các client hiện đại.

---

### 2. Vai trò của @RequestBody

`@RequestBody` được sử dụng để nhận dữ liệu JSON từ HTTP Request và ánh xạ thành đối tượng Java.

Ví dụ client gửi:

```json
{
  "username": "admin",
  "password": "123456"
}
```

Controller:

```java
@PostMapping("/login")
public String login(
        @RequestBody LoginRequest request) {

    return request.getUsername();
}
```

Spring Boot sẽ tự động chuyển JSON thành đối tượng LoginRequest.

Nhờ đó lập trình viên không cần tự đọc và phân tích dữ liệu từ request.

---

### 3. Vai trò của ResponseEntity

`ResponseEntity` cho phép kiểm soát toàn bộ HTTP Response bao gồm:

* Body
* Status Code
* Header

Ví dụ:

```java
return ResponseEntity.ok(response);
```

Trả về:

```http
200 OK
```

Ví dụ:

```java
return ResponseEntity.status(401)
        .body(response);
```

Trả về:

```http
401 Unauthorized
```

Nhờ ResponseEntity, API có thể phản hồi chính xác theo yêu cầu nghiệp vụ.

---

### 4. Tại sao sử dụng PasswordEncoder?

Không được lưu mật khẩu dạng Plain Text.

Ví dụ không an toàn:

```text
username: admin
password: 123456
```

Thay vào đó:

```java
String encodedPassword =
        passwordEncoder.encode("123456");
```

Kết quả:

```text
$2a$10$K7V.....
```

Khi đăng nhập:

```java
passwordEncoder.matches(
    rawPassword,
    encodedPassword
);
```

sẽ kiểm tra mật khẩu mà không cần giải mã dữ liệu.

Điều này giúp bảo vệ tài khoản người dùng khi database bị rò rỉ.

---

## Kết luận

* `@RestController` giúp xây dựng API JSON.
* `@RequestBody` giúp nhận dữ liệu JSON từ client.
* `ResponseEntity` giúp trả về HTTP Status Code phù hợp.
* `PasswordEncoder` giúp bảo vệ mật khẩu bằng cơ chế băm an toàn.
* Đây là các thành phần nền tảng để xây dựng hệ thống xác thực RESTful hiện đại.
