# Product Management API - Spring Boot 3

## 🎯 Mô tả dự án
REST API quản lý sản phẩm và danh mục với Spring Boot 3, Spring Security 6, JWT Authentication, và MySQL.

## 🚀 Công nghệ
- **Spring Boot 3.4.12** | **Spring Security 6** | **JWT (JJWT 0.11.5)**
- **Spring Data JPA** | **MySQL 8.0** | **Swagger/OpenAPI 3**
- **Lombok** | **Maven** | **BCrypt Password Encoding**

## ⚙️ Cài đặt & Chạy

1. **Cấu hình MySQL** - Sửa `application.properties`:
```properties
spring.datasource.password=123456  # Thay đổi password của bạn
```

2. **Chạy ứng dụng:**
```bash
mvnw spring-boot:run
```

3. **Import dữ liệu mẫu** (optional):
```bash
mysql -u root -p product_db < sample_data.sql
mysql -u root -p product_db < sample_users.sql
```

4. **Truy cập:**
- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- Postman: Mở Postman Desktop hoặc Web tại `https://www.postman.com/`

## 📌 API Endpoints

### 🔓 Public APIs (không cần token)
| Method | Endpoint | Mô tả |
|--------|----------|-------|
| GET | `/api/categories` | Tất cả danh mục |
| GET | `/api/products/category/{id}` | **Sản phẩm theo danh mục** |
| GET | `/api/products/best-selling` | **Top 10 bán chạy** |
| GET | `/api/products/recent` | **Sản phẩm ≤ 7 ngày** |

### 🔐 Protected APIs (cần JWT token)
| Method | Endpoint | Mô tả |
|--------|----------|-------|
| POST | `/api/categories` | Tạo danh mục |
| POST | `/api/products` | Tạo sản phẩm |
| PUT | `/api/categories/{id}` | Cập nhật danh mục |
| DELETE | `/api/products/{id}` | Xóa sản phẩm |

### 🔑 Authentication APIs
| Method | Endpoint | Mô tả |
|--------|----------|-------|
| POST | `/api/auth/register` | Đăng ký user mới |
| POST | `/api/auth/login` | Đăng nhập (nhận JWT token) |

## ✅ Tính năng đã hoàn thành

**Yêu cầu đề bài (4 APIs):**
- ✅ Hiển thị tất cả danh mục
- ✅ Hiển thị sản phẩm theo danh mục
- ✅ Top 10 sản phẩm bán chạy (ORDER BY soldQuantity DESC)
- ✅ Sản phẩm tạo trong 7 ngày (WHERE createdAt >= NOW() - 7 days)

**Spring IOC Container:**
- ✅ @Configuration & @Bean annotations
- ✅ Singleton, Prototype, Request, Session scopes
- ✅ ApplicationContext.getBean() demonstrations

**Spring Security 6 + JWT:**
- ✅ SecurityFilterChain với .permitAll() và .authenticated()
- ✅ CustomUserDetailsService (database authentication)
- ✅ JwtTokenProvider (HS512, 24h expiration)
- ✅ JwtAuthenticationFilter (Bearer token validation)
- ✅ BCrypt password encoding

**Extras:**
- ✅ Swagger UI với JWT authorization
- ✅ CRUD hoàn chỉnh (Category, Product, User)
- ✅ JPA Relationships (Category 1-N Product)
- ✅ Auto timestamps (@PrePersist, @PreUpdate)

## Kết quả test API (Screenshots)

### 1. GET All Categories - Hiển thị tất cả danh mục
![alt text](<Sản phẩm theo danh mục-1.jpg>)

**API:** `GET http://localhost:8080/api/categories`


### 2. GET Products by Category - Sản phẩm theo danh mục
![alt text](<Sản phẩm theo danh mục-2.jpg>)
**API:** `GET http://localhost:8080/api/products/category/1`


### 3. GET Best Selling Products - Top 10 sản phẩm bán chạy
![alt text](<Top 10 sản phẩm bán chạy-1.jpg>)

**API:** `GET http://localhost:8080/api/products/best-selling`


### 4. GET Recent Products - Sản phẩm tạo trong 7 ngày
  ![alt text](<Sản phẩm tạo trong vòng 7 ngày-1.jpg>)

**API:** `GET http://localhost:8080/api/products/recent`


### 5. Spring Security & JWT Authentication

#### 5.1. POST Register - Đăng ký user mới
![alt text](<Test Register (Đăng ký)-1.jpg>)

**API:** `POST http://localhost:8080/api/auth/register`

---

#### 5.2. POST Login - Đăng nhập
![alt text](<Test Login (Đăng nhập)-1.jpg>)

**API:** `POST http://localhost:8080/api/auth/login`

---

#### 5.3. POST Category với JWT Token - Protected API
![alt text](<Test Protected API với JWT Token-1.jpg>)

**API:** `POST http://localhost:8080/api/categories`

✅ **Chứng minh:** Spring Security 6 + JWT Authentication hoạt động hoàn hảo!

---

## 📝 Lưu ý quan trọng

- Database tự động tạo khi chạy lần đầu (`spring.jpa.hibernate.ddl-auto=update`)
- Đổi password MySQL trong `application.properties` trước khi chạy
- JWT secret key: 512+ bits (HS512 algorithm requirement)
- Default user credentials: admin/123456 (sau khi import `sample_users.sql`)

## 📚 Tài liệu tham khảo
- [QUICKSTART.md](QUICKSTART.md) - Hướng dẫn chạy nhanh 5 phút
- [SECURITY_GUIDE.md](SECURITY_GUIDE.md) - Chi tiết Spring Security & JWT
- [JWT_TESTING_GUIDE.md](JWT_TESTING_GUIDE.md) - Hướng dẫn test Postman

---

**Developed with ❤️ using Spring Boot 3**
